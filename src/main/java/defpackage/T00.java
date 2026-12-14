package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class T00 {
    public static final HashSet b = new HashSet();
    public final Context a;

    public T00(Context context) {
        this.a = context;
    }

    public static String a(File file, InterfaceC0139Bi0 interfaceC0139Bi0) {
        StringBuilder sb = new StringBuilder();
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file), 8192));
            try {
                for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                    if (!nextEntry.isDirectory() && ((Boolean) interfaceC0139Bi0.k(nextEntry.getName())).booleanValue()) {
                        sb.append(i(new String(AbstractC9048xf3.g(zipInputStream), SD.a)));
                        sb.append('\n');
                    }
                    zipInputStream.closeEntry();
                }
                AbstractC8254uh3.a(zipInputStream, null);
                String strL = AbstractC6494o8.l(sb);
                if (strL.length() == 0) {
                    strL = null;
                }
                if (strL != null) {
                    return AbstractC5868ln2.p0(8000, strL);
                }
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(zipInputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0055 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[ORIG_RETURN, RETURN] */
    public static String d(File file) {
        switch (AbstractC3946ed0.i(file).toLowerCase(Locale.ROOT)) {
            case "csv":
                return "text/plain";
            case "pdf":
                return "application/pdf";
            case "txt":
                return "text/plain";
            case "docx":
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "pptx":
                return "application/vnd.openxmlformats-officedocument.presentationml.presentation";
            case "xlsx":
                return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            default:
                return "*/*";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r0.equals("txt") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (r0.equals("csv") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        return defpackage.AbstractC5868ln2.p0(8000, defpackage.AbstractC3946ed0.m(r3));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(java.io.File r3) {
        /*
            java.lang.String r0 = defpackage.AbstractC3946ed0.i(r3)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            int r1 = r0.hashCode()
            switch(r1) {
                case 98822: goto L59;
                case 115312: goto L4f;
                case 3088960: goto L33;
                case 3447940: goto L23;
                case 3682393: goto L12;
                default: goto L11;
            }
        L11:
            goto L61
        L12:
            java.lang.String r1 = "xlsx"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1c
            goto L61
        L1c:
            WR r0 = defpackage.WR.r0
            java.lang.String r3 = a(r3, r0)
            goto L6d
        L23:
            java.lang.String r1 = "pptx"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2c
            goto L61
        L2c:
            WR r0 = defpackage.WR.q0
            java.lang.String r3 = a(r3, r0)
            goto L6d
        L33:
            java.lang.String r1 = "docx"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3c
            goto L61
        L3c:
            java.lang.String r0 = "word/document.xml"
            java.util.List r0 = java.util.Collections.singletonList(r0)
            Xa r1 = new Xa
            r2 = 9
            r1.<init>(r2, r0)
            java.lang.String r3 = a(r3, r1)
            goto L6d
        L4f:
            java.lang.String r1 = "txt"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L63
            goto L61
        L59:
            java.lang.String r1 = "csv"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L63
        L61:
            r3 = 0
            goto L6d
        L63:
            java.lang.String r3 = defpackage.AbstractC3946ed0.m(r3)
            r0 = 8000(0x1f40, float:1.121E-41)
            java.lang.String r3 = defpackage.AbstractC5868ln2.p0(r0, r3)
        L6d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.T00.e(java.io.File):java.lang.String");
    }

    public static void f(File file) {
        HashSet hashSet = b;
        synchronized (hashSet) {
            hashSet.remove(file.getAbsolutePath());
        }
    }

    public static String h(String str) {
        String strT0 = AbstractC5868ln2.t0(AbstractC2951au1.g("[^\\p{L}\\p{N}\\p{M}]+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "-"), '-');
        return strT0.length() == 0 ? "document" : strT0;
    }

    public static String i(String str) {
        return AbstractC5868ln2.s0(Pattern.compile("\n{3,}").matcher(AbstractC2951au1.g("[ \\t]+\n", AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC2951au1.g("<[^>]+>", AbstractC2951au1.g("</c>|</is>", AbstractC2951au1.g("</a:p>|</w:p>|</a:r>", str, "\n"), "\t"), ""), "&amp;", "&", false), "&lt;", "<", false), "&gt;", ">", false), "&quot;", "\"", false), "\n")).replaceAll("\n\n")).toString();
    }

    public static void l(File file, InterfaceC0139Bi0 interfaceC0139Bi0) {
        File parentFile = file.getParentFile();
        StringBuilder sbM = AbstractC0094Ax.m(".", file.getName(), ".", System.nanoTime());
        sbM.append(".tmp");
        File file2 = new File(parentFile, sbM.toString());
        try {
            interfaceC0139Bi0.k(file2);
            FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
            try {
                fileOutputStream.getFD().sync();
                AbstractC8254uh3.a(fileOutputStream, null);
                if (file2.renameTo(file)) {
                    if (file2.exists()) {
                        file2.delete();
                    }
                } else {
                    throw new IOException("rename to " + file.getName() + " failed");
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (file2.exists()) {
                file2.delete();
            }
            throw th3;
        }
    }

    public final File b(String str, String str2) {
        File fileG = g();
        return new File(fileG, AbstractC6731p13.b(h(str), str2, new S00(fileG, 0)));
    }

    public final File c(String str) {
        Object next;
        Object next2;
        List<File> listK = k();
        if (listK.isEmpty()) {
            return null;
        }
        Iterator it = listK.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n(((File) next).getName(), str));
        File file = (File) next;
        if (file != null) {
            return file;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listK, 10));
        for (File file2 : listK) {
            arrayList.add(new C5911ly1(file2, Float.valueOf(Z93.l(str, AbstractC5868ln2.o0(file2.getName(), ".")))));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) ((C5911ly1) obj).P).floatValue() >= 0.55f) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                float fFloatValue = ((Number) ((C5911ly1) next2).P).floatValue();
                do {
                    Object next3 = it2.next();
                    float fFloatValue2 = ((Number) ((C5911ly1) next3).P).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        next2 = next3;
                        fFloatValue = fFloatValue2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next2 = null;
        }
        C5911ly1 c5911ly1 = (C5911ly1) next2;
        if (c5911ly1 != null) {
            return (File) c5911ly1.O;
        }
        return null;
    }

    public final File g() {
        File file = new File(this.a.getExternalFilesDir(null), "documents");
        file.mkdirs();
        return file;
    }

    public final Uri j(File file) {
        Context context = this.a;
        return FileProvider.d(context, context.getPackageName() + ".fileprovider", file);
    }

    public final List k() {
        File[] fileArrListFiles = g().listFiles(new TL(3));
        return fileArrListFiles != null ? AbstractC0450Ei.Q(fileArrListFiles) : Q50.O;
    }
}
