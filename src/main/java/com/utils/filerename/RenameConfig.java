package com.utils.filerename;

import java.util.Set;

public class RenameConfig {

    public String rootFolder;
    public boolean previewMode = true;
    public boolean enableUndoLog = true;
    public String historyFile = "rename_history.txt";

    public Set<String> fileTypes = Set.of(
            ".png", ".jpg", ".jpeg", ".gif", ".bmp", ".mp4", ".pdf"
    );

    public RenameConfig(String rootFolder) {
        this.rootFolder = rootFolder;
    }
}

