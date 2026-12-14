package defpackage;

import androidx.security.crypto.MasterKey;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.zip.CRC32;
import org.json.JSONObject;

/* JADX INFO: renamed from: ff3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4227ff3 {
    public static final void a(long j, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-716124955);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(za2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            EQ eq = DA2.a;
            AbstractC4242fi3.b(new JM1[]{AbstractC6494o8.e(j, RS.a), eq.a(((ZA2) c7639sQ.l(eq)).e(za2))}, interfaceC0555Fi0, c7639sQ, ((i2 >> 3) & 112) | 8);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new IM1(j, za2, interfaceC0555Fi0, i, 0);
        }
    }

    public static String b(JSONObject jSONObject) {
        Object objOpt = jSONObject.opt("error");
        if (objOpt instanceof JSONObject) {
            String strI = i("message", (JSONObject) objOpt);
            if (!(!AbstractC8011tn2.o(strI))) {
                strI = null;
            }
            if (strI != null) {
                return strI;
            }
        } else if ((objOpt instanceof String) && (!AbstractC8011tn2.o((CharSequence) objOpt))) {
            return (String) objOpt;
        }
        String strI2 = i("message", jSONObject);
        if (!AbstractC8011tn2.o(strI2)) {
            return strI2;
        }
        return null;
    }

    public static String c(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (!AbstractC8011tn2.u(string, "data:", true)) {
            return null;
        }
        int iK = AbstractC5868ln2.K(string, ',', 0, false, 6);
        if (iK < 0 || !AbstractC5868ln2.x(string.substring(0, iK), ";base64", true)) {
            return null;
        }
        String strSubstring = string.substring(iK + 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strSubstring.length(); i++) {
            char cCharAt = strSubstring.charAt(i);
            if (!Qg3.j(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        if (string2.length() > 0) {
            return string2;
        }
        return null;
    }

    public static AbstractC3959ef3 d(String str) {
        String strC = c(str);
        if (strC != null) {
            return new C1546Ow0(strC);
        }
        String string = AbstractC5868ln2.s0(str).toString();
        return (AbstractC8011tn2.u(string, "http://", false) || AbstractC8011tn2.u(string, "https://", false)) ? new C1650Pw0(string) : new C1442Nw0("image ka address samajh nahi aaya");
    }

    public static byte[] e(int i, String str) {
        byte[] bytes = str.getBytes(SD.a);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(bytes.length + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(827545165).putInt(1).putInt(i).putInt(bytes.length).put(bytes);
        return byteBufferOrder.array();
    }

    public static AbstractC3959ef3 f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strI = i("b64_json", jSONObject);
        if (!(!AbstractC8011tn2.o(strI))) {
            strI = null;
        }
        if (strI != null) {
            return new C1546Ow0(h(strI));
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image_url");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("imageUrl");
        }
        String strI2 = jSONObjectOptJSONObject != null ? i("url", jSONObjectOptJSONObject) : null;
        if (strI2 == null) {
            strI2 = "";
        }
        if (AbstractC8011tn2.o(strI2)) {
            strI2 = i("image_url", jSONObject);
        }
        if (AbstractC8011tn2.o(strI2)) {
            strI2 = AbstractC8011tn2.u(i("type", jSONObject), "image", false) ? i("url", jSONObject) : "";
        }
        if (!AbstractC8011tn2.o(strI2)) {
            return d(strI2);
        }
        return null;
    }

    public static C3869eK2 g(File file, String str) {
        Object nu1;
        byte[] bArr;
        int i;
        int i2;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        C3869eK2 c3869eK2 = new C3869eK2(file, str);
        byte[] bArrE = e(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, str);
        if (file.isFile()) {
            try {
                nu1 = AbstractC3946ed0.k(file);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            bArr = (byte[]) nu1;
        } else {
            bArr = null;
        }
        if (bArr == null || bArr.length < bArrE.length || !Arrays.equals(AbstractC0450Ei.r(bArr, 0, bArrE.length), bArrE)) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArrE);
                fileOutputStream.flush();
                try {
                    fileOutputStream.getFD().sync();
                } catch (Throwable unused) {
                }
                AbstractC8254uh3.a(fileOutputStream, null);
                return c3869eK2;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(fileOutputStream, th2);
                    throw th3;
                }
            }
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        int length = bArrE.length;
        byte[] bArr2 = new byte[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        while (length < bArr.length) {
            byte b = bArr[length];
            if (b != 1) {
                i = b != 2 ? -1 : 13;
            } else {
                i = 281;
            }
            if (i >= 0 && (i2 = length + i) <= bArr.length) {
                CRC32 crc32 = new CRC32();
                crc32.update(bArr, length, i - 4);
                if (byteBufferOrder.getInt(i2 - 4) != ((int) crc32.getValue())) {
                    break;
                }
                long j = byteBufferOrder.getLong(length + 1);
                if (b == 1) {
                    long j2 = byteBufferOrder.getLong(length + 9);
                    float f = byteBufferOrder.getFloat(length + 17);
                    System.arraycopy(bArr, length + 21, bArr2, 0, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                    c3869eK2.c(j, j2, f, bArr2);
                } else {
                    Integer num = (Integer) c3869eK2.k.remove(Long.valueOf(j));
                    if (num != null) {
                        c3869eK2.i[num.intValue()] = false;
                    }
                    c3869eK2.l++;
                }
                length = i2;
            } else {
                break;
            }
        }
        if (length < bArr.length) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.setLength(length);
                AbstractC8254uh3.a(randomAccessFile, null);
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC8254uh3.a(randomAccessFile, th4);
                    throw th5;
                }
            }
        }
        return c3869eK2;
    }

    public static String h(String str) {
        String strC = c(str);
        if (strC != null) {
            return strC;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Qg3.j(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String i(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        String str2 = objOpt instanceof String ? (String) objOpt : null;
        return str2 == null ? "" : str2;
    }
}
