FROM eclipse-temurin:8-jdk

ENV CATALINA_HOME=/usr/local/tomcat
ENV PATH=${CATALINA_HOME}/bin:${PATH}
ENV TOMCAT_VERSION=8.5.53
ENV TOMCAT_SHA512=9ab2d12c068e1f9037d683b42ed998206a53fa2ab8dbb7bd49e1c6195db94b622542f18dcaee929e41b7491744f98a8e9aa9ca3ba768b82af2db3c5635ed7ebd

WORKDIR ${CATALINA_HOME}

RUN set -eux; \
    apt-get update; \
    apt-get install -y --no-install-recommends curl; \
    curl -fsSL "https://archive.apache.org/dist/tomcat/tomcat-8/v${TOMCAT_VERSION}/bin/apache-tomcat-${TOMCAT_VERSION}.tar.gz" \
      -o /tmp/tomcat.tar.gz; \
    echo "${TOMCAT_SHA512}  /tmp/tomcat.tar.gz" | sha512sum -c -; \
    tar -xzf /tmp/tomcat.tar.gz --strip-components=1 -C "${CATALINA_HOME}"; \
    rm -f /tmp/tomcat.tar.gz; \
    rm -rf webapps/docs webapps/examples webapps/host-manager; \
    apt-get purge -y --auto-remove curl; \
    rm -rf /var/lib/apt/lists/*

EXPOSE 8080

CMD ["catalina.sh", "run"]
