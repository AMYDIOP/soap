package com.groupeisi.soap.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig {

    @Bean(name="schema")
    public XsdSchema banqueSchema(){
        return new SimpleXsdSchema( new ClassPathResource("schema/schema.xsd"));
    }

    @Bean(name = "banque")
    public DefaultWsdl11Definition banqueWsdl(@Qualifier("schema") XsdSchema banqueSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("BanquePort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://www.groupeisi.com/banque");
        wsdl11Definition.setSchema(banqueSchema);
        return wsdl11Definition;}
}
