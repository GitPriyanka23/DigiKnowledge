package Smart_Bulk_FileRenamer;

import com.utils.filerename.RenameConfig;
import com.utils.filerename.SmartFileRenamerUtil;
import org.testng.annotations.AfterSuite;

public class test {

    @AfterSuite
    public void renameScreenshots() throws Exception {

        RenameConfig config =
                new RenameConfig("C:\\Users\\dawan\\OneDrive\\Pictures");

        config.previewMode = false;

        SmartFileRenamerUtil.rename(config);
    }
}
