package defpackage;

import androidx.security.crypto.MasterKey;
import com.getmaya.android.data.memory.search.MemEmbedNative;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: mn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6136mn2 {
    public static final OV1 a = new OV1(0.16f, 0.1f, 0.08f, 0.1f);

    public static void a(StringBuilder sb, Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (interfaceC0139Bi0 != null) {
            sb.append((CharSequence) interfaceC0139Bi0.k(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static void b(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
    }

    public static float[] c(float[] fArr) {
        double d = 0.0d;
        for (int i = 0; i < 256; i++) {
            double d2 = fArr[i];
            d += d2 * d2;
        }
        double dSqrt = Math.sqrt(d);
        if (dSqrt == 0.0d) {
            return new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        }
        float[] fArr2 = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        for (int i2 = 0; i2 < 256; i2++) {
            fArr2[i2] = (float) (((double) fArr[i2]) / dSqrt);
        }
        return fArr2;
    }

    public static boolean d(File file) {
        return new File(file, "model.onnx").isFile() && new File(file, "model.onnx_data").isFile() && new File(file, "tokenizer.bin").isFile();
    }

    public static AbstractC6756p63 e(File file, int i) {
        if (!d(file)) {
            return C4070f50.d;
        }
        if (!MemEmbedNative.INSTANCE.getAvailable()) {
            return C4070f50.e;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "tokenizer.bin"), "r");
            try {
                C0459Ek0 c0459Ek0 = new C0459Ek0(randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length()));
                AbstractC8254uh3.a(randomAccessFile, null);
                long jNativeOpen = MemEmbedNative.nativeOpen(new File(file, "model.onnx").getAbsolutePath(), i);
                if (jNativeOpen == 0) {
                    String strNativeLastError = MemEmbedNative.nativeLastError();
                    if (strNativeLastError == null) {
                        strNativeLastError = "?";
                    }
                    return new C3802e50("model: ".concat(AbstractC5868ln2.p0(120, strNativeLastError)));
                }
                if (MemEmbedNative.nativeDims(jNativeOpen) < 256) {
                    MemEmbedNative.nativeClose(jNativeOpen);
                    return new C3802e50("model dims");
                }
                String strP0 = AbstractC5868ln2.p0(12, c0459Ek0.d);
                long length = new File(file, "model.onnx").length();
                long length2 = new File(file, "model.onnx_data").length();
                StringBuilder sbM = AbstractC0094Ax.m("eg2-q4:256:tok-", strP0, ":", length);
                sbM.append(":");
                sbM.append(length2);
                return new C4338g50(new C4606h50(c0459Ek0, jNativeOpen, sbM.toString()));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(randomAccessFile, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            return new C3802e50("tokenizer ".concat(th3.getClass().getSimpleName()));
        }
    }

    public static String f(File file) {
        if (!d(file)) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "tokenizer.bin"), "r");
            try {
                byte[] bArr = new byte[32];
                randomAccessFile.seek(randomAccessFile.length() - ((long) 32));
                randomAccessFile.readFully(bArr);
                String str = "eg2-q4:256:tok-" + AbstractC5868ln2.p0(12, AbstractC0450Ei.D(bArr, "", null, null, C5120j10.Z, 30)) + ":" + new File(file, "model.onnx").length() + ":" + new File(file, "model.onnx_data").length();
                AbstractC8254uh3.a(randomAccessFile, null);
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(randomAccessFile, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String g(String str) {
        int length;
        List listS = AbstractC5868ln2.S(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!Qg3.j(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) AbstractC6552oM.Y(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listS.size();
        int iF = AbstractC6820pM.f(listS);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listS.iterator();
        while (true) {
            if (!it2.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                AbstractC6552oM.P(arrayList3, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it2.next();
            int i = length + 1;
            if (length < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String str3 = (String) next;
            String strA = ((length == 0 || length == iF) && AbstractC8011tn2.o(str3)) ? null : AbstractC5868ln2.A(iIntValue, str3);
            if (strA != null) {
                arrayList3.add(strA);
            }
            length = i;
        }
    }

    public static String h(String str) {
        if (!(!AbstractC8011tn2.o("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listS = AbstractC5868ln2.S(str);
        int length = str.length();
        listS.size();
        int iF = AbstractC6820pM.f(listS);
        ArrayList arrayList = new ArrayList();
        Iterator it = listS.iterator();
        int i = 0;
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                AbstractC6552oM.P(arrayList, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String str2 = (String) next;
            if ((i != 0 && i != iF) || !AbstractC8011tn2.o(str2)) {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!Qg3.j(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && str2.startsWith("|", i3)) {
                    strSubstring = str2.substring(i3 + 1);
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i = i2;
        }
    }
}
