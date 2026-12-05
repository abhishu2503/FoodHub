package com.foodhub.ai;
import org.springframework.ai.chat.client.ChatClient; import org.springframework.stereotype.Service;
@Service public class FoodAiService {
 private final ChatClient chat;
 public FoodAiService(ChatClient.Builder builder){this.chat=builder.build();}
 public String ask(String question){return chat.prompt().system("You are FoodHub's friendly food assistant. Recommend only foods that are generally suitable; do not claim live inventory or place orders. Keep answers concise. The demo menu includes pizza, burgers, wraps, sides, desserts and drinks. Prices are in INR.").user(question).call().content();}
}
