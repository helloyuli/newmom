FROM artifactory.anta.com/docker-gmom/graalvm:java17-native
RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime
RUN echo 'Asia/Shanghai' >/etc/timezone
ENV SERVER_PORT=8010 LANG=C.UTF-8 LC_ALL=C.UTF-8
EXPOSE ${SERVER_PORT}

ADD mom-lower-code.jar mom-lower-code.jar

ENTRYPOINT ["java", \
            "-Djava.security.egd=file:/dev/./urandom", \
            "-Dserver.port=${SERVER_PORT}", \
           " ", \
            "-jar", "mom-lower-code.jar"]
