import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import java.util.Properties;
import java.util.UUID;

public class CommitLogProducer {
    public static void main(String[] args) throws Exception {
        int count = Integer.parseInt(args[0]);
        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");
        props.put("key.serializer","org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer","org.apache.kafka.common.serialization.StringSerializer");
        KafkaProducer<String, String> producer = new KafkaProducer<>(props);

        for(int i=0; i<count; i++){
            String event = String.format("{\"event_id\":\"%s\",\"timestamp\":%d,\"op_type\":\"UPDATE\",\"key\":\"doc:%s\",\"value\":{\"status\":\"archived\"}}",
                    UUID.randomUUID(), System.currentTimeMillis(), UUID.randomUUID().toString().substring(0,4));
            producer.send(new ProducerRecord<>("commit-log", event));
        }
        producer.close();
        System.out.println("Produced " + count + " messages to commit-log");
    }
}
