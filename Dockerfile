FROM openjdk:8-jdk
LABEL maintainer="DevopsNielsen"

COPY saiku /usr/local/saiku

RUN chmod +x /usr/local/saiku/start-saiku.sh
RUN chmod -R +x /usr/local/saiku/tomcat/bin/
WORKDIR /usr/local/saiku/
EXPOSE 8080
ENTRYPOINT ["/bin/bash", "-c", "/usr/local/saiku/start-saiku.sh && tail -f /usr/local/saiku/tomcat/logs/catalina.out"]

