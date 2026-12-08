package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveSharesResource {
protected final Client client;
public AppDriveSharesResource(Client client) {this.client=client;}
public AppDriveSharesContentResource content() { return new AppDriveSharesContentResource(client); }
public AppDriveSharesDownloadResource download() { return new AppDriveSharesDownloadResource(client); }
public AppDriveSharesMetaResource meta() { return new AppDriveSharesMetaResource(client); }
public AppDriveSharesPreviewResource preview() { return new AppDriveSharesPreviewResource(client); }
}
