package com.utils.filerename;

public class RenameRunner {

    public static void main(String[] args) throws Exception {

        RenameConfig config =
                new RenameConfig("C:\\Users\\dawan\\OneDrive\\Pictures");

        config.previewMode = false;     // check first
        config.enableUndoLog = true;

        SmartFileRenamerUtil.rename(config);

        // To undo later:
        // SmartFileRenamerUtil.undo("rename_history.txt");
    }
}
