package com.qwenwork.enterprise;

import java.util.*;

/** A wire request. Maps preserve absent fields versus explicit JSON null. */
public class Request {
  public Map<String, Object> path = new LinkedHashMap<>(),
      query = new LinkedHashMap<>(),
      headers = new LinkedHashMap<>();
  public Object body;

  public Request path(String key, Object value) {
    path.put(key, value);
    return this;
  }

  public Request query(String key, Object value) {
    query.put(key, value);
    return this;
  }

  public Request header(String key, Object value) {
    headers.put(key, value);
    return this;
  }

  public Request body(Object value) {
    body = value;
    return this;
  }
}
