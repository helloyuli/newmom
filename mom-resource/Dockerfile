FROM artifactory.anta.com/docker-gmom/graalvm:java17-native
RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime \
&& echo 'Asia/Shanghai' >/etc/timezone
ENV LANG=C.UTF-8 \
LC_ALL=C.UTF-8 \
JAVA_OPTS="-Xms1024m -Xmx1024m  " \
SPRING_OPTS="" \
AGENT_OPTS=" " \
SERVER_PORT=8100

EXPOSE ${SERVER_PORT}


ADD mom-resource.jar mom-resource.jar

CMD java -Djava.security.egd=file:/dev/./urandom -Dserver.port=${SERVER_PORT} ${AGENT_OPTS} ${JAVA_OPTS} -jar mom-resource.jar ${SPRING_OPTS}
            
