FROM ubuntu:latest
LABEL authors="bollokakos"

ENTRYPOINT ["top", "-b"]