# Estágio 1: Build Nativo
FROM quay.io/quarkus/ubi-quarkus-mandrel-builder-image:jdk-21 AS build
USER quarkus
WORKDIR /code

# Copia configurações do Gradle
COPY --chown=quarkus:quarkus gradle gradle
COPY --chown=quarkus:quarkus gradlew .
COPY --chown=quarkus:quarkus build.gradle .
COPY --chown=quarkus:quarkus settings.gradle .
COPY --chown=quarkus:quarkus gradle.properties .

RUN sed -i 's/\r$//' gradlew

RUN chmod +x gradlew

COPY --chown=quarkus:quarkus src src

RUN ./gradlew build -Dquarkus.native.enabled=true -Dquarkus.native.container-build=false -Dquarkus.package.jar.enabled=false

FROM registry.access.redhat.com/ubi8/ubi-minimal:8.9
WORKDIR /work/

COPY --from=build /code/build/*-runner /work/application

RUN chmod 775 /work /work/application \
  && chown -R 1001 /work \
  && chmod "g+rwX" /work \
  && chown -R 1001:root /work

EXPOSE 8081
USER 1001

CMD ["./application", "-Dquarkus.http.host=0.0.0.0"]