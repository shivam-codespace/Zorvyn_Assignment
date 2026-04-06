package in.finance.kafka.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.Deserializer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.EnableKafkaRetryTopic;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import in.finance.constant.AppConstant;

@Configuration
@EnableKafka
public class KafkaConsumerConfig {

	@Bean
	public ConsumerFactory<String,Object> consumerFactory() {
	    Map<String, Object> configProps = new HashMap<String, Object>();

	    configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, AppConstant.HOST);
	    configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
	    configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
	    
	    JsonDeserializer<Object> deserializer = new JsonDeserializer<>();
	    deserializer.addTrustedPackages("*"); // IMPORTANT
	    deserializer.setUseTypeHeaders(false);
	    //deserializer.setRemoveTypeHeaders(false);
	    deserializer.setUseTypeMapperForKey(true);


	    return new DefaultKafkaConsumerFactory<>(configProps, new StringDeserializer(), deserializer);
	}
	
	 
	 
	@Bean
	public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerContainerFactory() {
	    ConcurrentKafkaListenerContainerFactory<String, Object> factory =
	        new ConcurrentKafkaListenerContainerFactory<>();

	    factory.setConsumerFactory(consumerFactory());

	    return factory;
	}
}
