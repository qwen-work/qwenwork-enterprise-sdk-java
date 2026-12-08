package com.qwenwork.enterprise;

import java.io.IOException;

public final class UploadError extends IOException {
  public final String stage, uploadSessionId;

  public UploadError(String stage, String id, Throwable cause) {
    super("File upload failed during " + stage, cause);
    this.stage = stage;
    uploadSessionId = id;
  }
}
