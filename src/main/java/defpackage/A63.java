package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class A63 {
    public static final C2659Zo1 a = new C2659Zo1("NO_VALUE", 7);

    public static final C3398ca2 a(int i, int i2, int i3) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("replay cannot be negative, but was ", i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("extraBufferCapacity cannot be negative, but was ", i2).toString());
        }
        if (i <= 0 && i2 <= 0 && i3 != 1) {
            throw new IllegalArgumentException("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ".concat(AbstractC3708dj.u(i3)).toString());
        }
        int i4 = i2 + i;
        if (i4 < 0) {
            i4 = Reader.READ_DONE;
        }
        return new C3398ca2(i, i4, i3);
    }

    public static /* synthetic */ C3398ca2 b(int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = 1;
        }
        return a(i, i2, i3);
    }

    public static final void c(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static byte[] d(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static C0265Cn2 e(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("id", UUID.randomUUID().toString());
        String strOptString2 = jSONObject.optString("tag");
        String strK = k(jSONObject.optString("baseUrl"));
        String strJ = j(jSONObject.optString("apiKey"));
        String strJ2 = AbstractC0094Ax.j("model", jSONObject);
        String strOptString3 = jSONObject.optString("baseUrl");
        if (C0265Cn2.h.contains(strJ2) && AbstractC5868ln2.x(strOptString3, "groq", true)) {
            strJ2 = "openai/gpt-oss-120b";
        }
        return new C0265Cn2(strOptString, strOptString2, strK, strJ, strJ2, jSONObject.optString("kind", "openai"), jSONObject.optBoolean("enabled", true));
    }

    public static final InterfaceC9308ye0 f(Z92 z92, PU pu, int i, int i2) {
        return ((i == 0 || i == -3) && i2 == 1) ? z92 : new DD(i, i2, pu, z92);
    }

    public static byte[] g(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw new IllegalStateException(AbstractC6494o8.j("Not enough bytes to read: ", i));
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] h(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long i(InputStream inputStream, int i) throws IOException {
        byte[] bArrG = g(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrG[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    public static String j(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Qg3.j(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String k(String str) {
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/');
        if (strV0.length() == 0) {
            return "";
        }
        if (AbstractC8011tn2.u(strV0, "http://", false) || AbstractC8011tn2.u(strV0, "https://", false)) {
            return strV0;
        }
        return AbstractC8011tn2.u(strV0, "/", false) ? "" : "https://".concat(strV0);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        l(byteArrayOutputStream, i, 2);
    }
}
