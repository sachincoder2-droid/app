package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Xj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2432Xj2 {
    public final long a = 16777216;
    public final File b;

    public C2432Xj2(Context context) {
        File file = new File(context.getCacheDir(), "speech");
        file.mkdirs();
        this.b = file;
    }

    public static String b(String str, String str2, String str3) {
        return AbstractC5868ln2.p0(32, AbstractC0450Ei.D(MessageDigest.getInstance("SHA-256").digest(AbstractC1258Mc0.k(str2, "|", str3, "|", str).getBytes(SD.a)), "", null, null, C0653Gg2.d0, 30)).concat(".pcm");
    }

    public final C3447ck2 a(String str, String str2, String str3) {
        File file = new File(this.b, b(str, str2, str3));
        C3447ck2 c3447ck2 = null;
        if (file.isFile() && file.length() > 4) {
            try {
                byte[] bArrK = AbstractC3946ed0.k(file);
                int i = (bArrK[0] & 255) | ((bArrK[1] & 255) << 8) | ((bArrK[2] & 255) << 16) | ((bArrK[3] & 255) << 24);
                if (8000 > i || i >= 48001) {
                    file.delete();
                } else {
                    file.setLastModified(System.currentTimeMillis());
                    c3447ck2 = new C3447ck2(AbstractC0450Ei.r(bArrK, 4, bArrK.length), i);
                }
            } catch (Exception unused) {
            }
        }
        return c3447ck2;
    }

    public final void c(String str, String str2, String str3, C3447ck2 c3447ck2) {
        File file = this.b;
        File file2 = new File(file, b(str, str2, str3));
        File file3 = new File(file, AbstractC3708dj.j(file2.getName(), ".tmp"));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                try {
                    int i = c3447ck2.b;
                    fileOutputStream.write(new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)});
                    fileOutputStream.write(c3447ck2.a);
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    AbstractC8254uh3.a(fileOutputStream, null);
                    if (!file3.renameTo(file2)) {
                        file3.delete();
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused2) {
            file3.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file4 : fileArrListFiles) {
                if (file4.isFile() && !AbstractC8011tn2.l(file4.getName(), ".tmp", false)) {
                    arrayList.add(file4);
                }
            }
            Iterator it = arrayList.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += ((File) it.next()).length();
            }
            long j = this.a;
            if (length <= j) {
                return;
            }
            for (File file5 : AbstractC6552oM.k0(arrayList, new O92(5))) {
                if (length <= j) {
                    return;
                }
                length -= file5.length();
                file5.delete();
            }
        }
    }
}
