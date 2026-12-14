package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: ed0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3946ed0 extends Y73 {
    public static void f(File file, String str) {
        byte[] bytes = str.getBytes(SD.a);
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(bytes);
            AbstractC8254uh3.a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static void g(File file, File file2, boolean z, int i) throws C5480kM {
        if ((i & 2) != 0) {
            z = false;
        }
        if (!file.exists()) {
            throw new H0(file, null, "The source file doesn't exist.");
        }
        if (file2.exists()) {
            if (!z) {
                throw new H0(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new H0(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new C5480kM(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[8192];
                for (int i2 = fileInputStream.read(bArr); i2 >= 0; i2 = fileInputStream.read(bArr)) {
                    fileOutputStream.write(bArr, 0, i2);
                }
                AbstractC8254uh3.a(fileOutputStream, null);
                AbstractC8254uh3.a(fileInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC8254uh3.a(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static boolean h(File file) {
        C1882Sc0 c1882Sc0 = new C1882Sc0(o(file, 2));
        while (true) {
            boolean z = true;
            while (c1882Sc0.hasNext()) {
                File file2 = (File) c1882Sc0.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static String i(File file) {
        return AbstractC5868ln2.j0(file.getName(), '.', "");
    }

    public static final C0947Jc0 j(C0947Jc0 c0947Jc0) {
        List<File> list = c0947Jc0.b;
        ArrayList arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (!AbstractC2894ag3.b(name, ".")) {
                if (!AbstractC2894ag3.b(name, "..")) {
                    arrayList.add(file);
                } else if (arrayList.isEmpty() || AbstractC2894ag3.b(((File) AbstractC6552oM.R(arrayList)).getName(), "..")) {
                    arrayList.add(file);
                } else {
                    NK.k(arrayList, 1);
                }
            }
        }
        return new C0947Jc0(c0947Jc0.a, arrayList);
    }

    public static byte[] k(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    O80 o80 = new O80(8193);
                    o80.write(i5);
                    AbstractC9048xf3.e(fileInputStream, o80);
                    int size = o80.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrC = o80.c();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    System.arraycopy(bArrC, 0, bArrCopyOf, i, o80.size());
                }
            }
            AbstractC8254uh3.a(fileInputStream, null);
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static ArrayList l(File file) {
        Charset charset = SD.a;
        ArrayList arrayList = new ArrayList();
        Ta3.a(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), new C4214fd0(arrayList, 0));
        return arrayList;
    }

    public static String m(File file) {
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), SD.a);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int i = inputStreamReader.read(cArr); i >= 0; i = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, i);
            }
            String string = stringWriter.toString();
            AbstractC8254uh3.a(inputStreamReader, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    public static File n(File file, File file2) {
        C0947Jc0 c0947Jc0J = j(Y73.d(file));
        C0947Jc0 c0947Jc0J2 = j(Y73.d(file2));
        String string = null;
        if (AbstractC2894ag3.b(c0947Jc0J.a, c0947Jc0J2.a)) {
            List list = c0947Jc0J2.b;
            int size = list.size();
            List list2 = c0947Jc0J.b;
            int size2 = list2.size();
            int iMin = Math.min(size2, size);
            int i = 0;
            while (i < iMin && AbstractC2894ag3.b(list2.get(i), list.get(i))) {
                i++;
            }
            StringBuilder sb = new StringBuilder();
            int i2 = size - 1;
            if (i <= i2) {
                while (true) {
                    if (!AbstractC2894ag3.b(((File) list.get(i2)).getName(), "..")) {
                        sb.append("..");
                        if (i2 != i) {
                            sb.append(File.separatorChar);
                        }
                        if (i2 != i) {
                            i2--;
                        } else {
                            if (i < size2) {
                                if (i < size) {
                                    sb.append(File.separatorChar);
                                }
                                AbstractC6552oM.P(AbstractC6552oM.D(list2, i), sb, File.separator, null, 124);
                            }
                            string = sb.toString();
                        }
                    }
                }
            } else {
                if (i < size2) {
                    if (i < size) {
                        sb.append(File.separatorChar);
                    }
                    AbstractC6552oM.P(AbstractC6552oM.D(list2, i), sb, File.separator, null, 124);
                }
                string = sb.toString();
            }
        }
        if (string != null) {
            return new File(string);
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + file2 + '.');
    }

    public static final C2090Uc0 o(File file, int i) {
        return new C2090Uc0(file, i, null, null, null, Reader.READ_DONE);
    }

    public static void p(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            AbstractC8254uh3.a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static void q(File file, String str) {
        p(file, str.getBytes(SD.a));
    }
}
