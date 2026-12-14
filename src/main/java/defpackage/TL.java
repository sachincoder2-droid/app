package defpackage;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TL implements FileFilter {
    public final /* synthetic */ int a;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.a) {
            case 0:
                return file.isDirectory();
            case 1:
                return file.isDirectory();
            case 2:
                return file.isFile() && AbstractC8011tn2.l(file.getName(), ".wav", true);
            case 3:
                return file.isFile() && !AbstractC8011tn2.u(file.getName(), ".", false);
            default:
                return file.isFile() && AbstractC8011tn2.l(file.getName(), ".wav", false);
        }
    }
}
