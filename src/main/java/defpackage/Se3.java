package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class Se3 {
    public static boolean a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = a(file2) && z;
        }
        return z;
    }

    public static float b(int i, int i2, float[] fArr) {
        int i3 = i * 3;
        int i4 = i2 * 3;
        float f = fArr[i3] - fArr[i4];
        float f2 = fArr[i3 + 1] - fArr[i4 + 1];
        float f3 = fArr[i3 + 2] - fArr[i4 + 2];
        return (f3 * f3) + (f2 * f2) + (f * f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01a7, code lost:
    
        if (r10.equals("upstream") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01ef, code lost:
    
        if (r10.equals("internal") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0236, code lost:
    
        if (r10.equals("banned") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x023f, code lost:
    
        if (r10.equals("suspended") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x024e, code lost:
    
        r1 = new defpackage.IH2(r0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:?, code lost:
    
        return new defpackage.JH2(3, r10);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.KH2 c(java.lang.String r19, int r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Se3.c(java.lang.String, int, boolean):KH2");
    }

    public static final void d(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void e(String str) {
        throw new IllegalStateException(str);
    }
}
