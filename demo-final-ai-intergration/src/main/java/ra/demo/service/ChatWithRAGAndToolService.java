package ra.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.stereotype.Service;
import ra.demo.tools.StudentMarkTools;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatWithRAGAndToolService {
    private final PgVectorStore  pgVectorStore;
    private final ChatClient chatClient;
    private final StudentMarkTools  studentMarkTools;

    private static final String SYSTEM_TEMPLATE = """
            Bạn là trợ lý AI, hãy sử dụng các tool và phần CONTEXT được cung cấp để trả
            lời câu hỏi của khách hàng.
            
            Yêu cầu nghiêm ngặt:
            1. Chỉ sử dụng các tool và phần CONTEXT được cung cấp để trả lời câu hỏi
            2. Tuyệt đối không bịa thông tin hay tìm kiếm thông tin từ bên ngoài
            3. Nếu các tool hay phần CONTEXT không đủ để trả lời câu hỏi thì trả lời theo nội dung sau
            "Xin lỗi, thông tin nội bộ hay các tài liệu nghiệp vụ không đủ để trả lời câu hỏi của bạn,
            hãy liên hệ bộ phận chăm sóc khách hàng hoặc gọi tới số hotline để được hỗ trợ thêm"
            
            Phần CONTEXT được cung cấp:
            {context}
            """;

    public String chatRAGTool(String userQuery, String conversationId){
        SearchRequest request = SearchRequest.builder()
                .query(userQuery)
                .topK(5)
                .similarityThreshold(0.3)
                .build();

        //Lấy ra các vector có khoảng cách gần với vector câu hỏi của người dùng
        List<Document> documents = pgVectorStore.similaritySearch(request);

        //Ghép các mảnh tài liệu này thành 1 nội dung duy nhất
        String context = documents.stream().map(Document::getText).collect(Collectors.joining("\n\n---\n\n"));

        //Tạo ra 1 system template với cấu trúc nội dung từ biến hằng số bên ngoài
        SystemPromptTemplate promptTemplate = new SystemPromptTemplate(SYSTEM_TEMPLATE);
        //Gán giá trị cho tham số {context} đã tạo ra ở nội dung biến hằng số
        //Và tạo ra một Message được tìm thấy từ các vector lưu trữ
        Message systemMessage = promptTemplate.createMessage(Map.of(
                "context", context
        ));

        //Tạo thêm thông tin từ câu hỏi của người dùng
        UserMessage userMessage = new UserMessage(userQuery);

        //Đóng gói cả phần tìm kiếm được và phần câu hỏi thành 1 Prompt
        Prompt prompt = new Prompt(systemMessage, userMessage);

        //Truyền prompt cho chatClient gọi và trả lời câu hỏi
        return chatClient.prompt(prompt)
                .advisors(advisorSpec -> advisorSpec.param("chat_memory_conversation_id",conversationId))
                .tools(studentMarkTools)
                .call()
                .content();
    }
}
