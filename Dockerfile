FROM payara/micro:6.2023.6
COPY target/jakarta-docker-dev.war $DEPLOY_DIR/ROOT.war
