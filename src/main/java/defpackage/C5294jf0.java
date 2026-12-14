package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: jf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5294jf0 {
    public static final C5294jf0 f = new C5294jf0(0);
    public static volatile boolean g;
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public C5294jf0(CharSequence charSequence, int i, Locale locale) {
        this.a = 5;
        this.d = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
        }
        if (i < 0 || i > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new RD(i, charSequence));
    }

    public static byte[] n(int i) {
        int i2 = i * 2;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        Charset charset = SD.a;
        byteBufferOrder.put("RIFF".getBytes(charset));
        byteBufferOrder.putInt(i2 + 36);
        byteBufferOrder.put("WAVE".getBytes(charset));
        byteBufferOrder.put("fmt ".getBytes(charset));
        byteBufferOrder.putInt(16);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putInt(16000);
        byteBufferOrder.putInt(32000);
        byteBufferOrder.putShort((short) 2);
        byteBufferOrder.putShort((short) 16);
        byteBufferOrder.put("data".getBytes(charset));
        byteBufferOrder.putInt(i2);
        return byteBufferOrder.array();
    }

    public synchronized void a(C7739sm2 c7739sm2, C4499gg2 c4499gg2, List list, boolean z) {
        try {
            this.e = list;
            ((C8791wi) this.d).h(new C5301jg2(AbstractC9320yg2.d(c7739sm2, c4499gg2, list, z), AbstractC9320yg2.k(c7739sm2, list, z), c7739sm2));
            while (true) {
                C8791wi c8791wi = (C8791wi) this.d;
                if (c8791wi.Q > this.b) {
                    c8791wi.o();
                } else {
                    this.c++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b(int i) {
        int i2 = this.b;
        int i3 = this.c;
        if (i > i3 || i2 > i) {
            throw new IllegalArgumentException(AbstractC3708dj.k(AbstractC1329Mu.k(i, i2, "Invalid offset: ", ". Valid range is [", " , "), i3, ']').toString());
        }
    }

    public synchronized void c() {
        ((C8791wi) this.d).clear();
        this.c = 0;
    }

    public void d(String str, String str2, float f2) {
        File file;
        if (g && (file = (File) this.d) != null) {
            try {
                if (this.c < 16000) {
                    return;
                }
                if (file.exists() || file.mkdirs()) {
                    File[] fileArrListFiles = file.listFiles(new TL(4));
                    if (fileArrListFiles != null && fileArrListFiles.length >= 200) {
                        if (fileArrListFiles.length > 1) {
                            O92 o92 = new O92(22);
                            if (fileArrListFiles.length > 1) {
                                Arrays.sort(fileArrListFiles, o92);
                            }
                        }
                        int length = fileArrListFiles.length - 200;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                try {
                                    fileArrListFiles[i].delete();
                                } catch (Throwable unused) {
                                }
                                if (i == length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    String str3 = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
                    File file2 = new File(file, str + "_" + System.currentTimeMillis() + "_" + str2 + "_" + str3 + ".wav");
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(n(this.c));
                        int i2 = this.c;
                        byte[] bArr = new byte[i2 * 2];
                        int i3 = this.b - i2;
                        if (i3 < 0) {
                            i3 += 64000;
                        }
                        for (int i4 = 0; i4 < i2; i4++) {
                            short s = ((short[]) this.e)[(i3 + i4) % 64000];
                            int i5 = i4 * 2;
                            bArr[i5] = (byte) (s & 255);
                            bArr[i5 + 1] = (byte) ((s >> 8) & 255);
                        }
                        fileOutputStream.write(bArr);
                        AbstractC8254uh3.a(fileOutputStream, null);
                        file2.getName();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public int e() {
        C1961Sw c1961Sw = (C1961Sw) this.e;
        if (c1961Sw == null) {
            return ((String) this.d).length();
        }
        return (c1961Sw.b - c1961Sw.b()) + (((String) this.d).length() - (this.c - this.b));
    }

    public boolean f(int i) {
        return i <= this.c && this.b + 1 <= i && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean g(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return Gg3.e(Character.codePointBefore((CharSequence) this.d, i));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001d  */
    public synchronized boolean h() {
        boolean z;
        C7739sm2 c7739sm2;
        C5301jg2 c5301jg2 = (C5301jg2) ((C8791wi) this.d).m();
        if (c5301jg2 != null && (c7739sm2 = c5301jg2.c) != null) {
            z = c7739sm2.i && this.c > 0;
        }
        return z;
    }

    public boolean i(int i) {
        return i < this.c && this.b <= i && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.d, i));
    }

    public boolean j(int i) {
        if (i >= this.c || this.b > i) {
            return false;
        }
        return Gg3.e(Character.codePointAt((CharSequence) this.d, i));
    }

    public synchronized C5911ly1 k() {
        if (this.c != 0 && !((C8791wi) this.d).isEmpty()) {
            if (this.c == 1) {
                return new C5911ly1(((C5301jg2) ((C8791wi) this.d).last()).a, 1);
            }
            List listM0 = AbstractC6552oM.m0(Math.min(this.c, ((C8791wi) this.d).Q), AbstractC6552oM.q0((C8791wi) this.d));
            List list = AbstractC9320yg2.a;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listM0, 10));
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                arrayList.add(((C5301jg2) it.next()).b);
            }
            return new C5911ly1(AbstractC9320yg2.b(arrayList, ((C5301jg2) AbstractC6552oM.R(listM0)).c, (List) this.e), Integer.valueOf(this.c));
        }
        return null;
    }

    public void l(int i, String str, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i, i2, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("start must be non-negative, but was ", i).toString());
        }
        C1961Sw c1961Sw = (C1961Sw) this.e;
        if (c1961Sw == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            int i3 = i - iMin;
            ((String) this.d).getChars(i3, i, cArr, 0);
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            ((String) this.d).getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            C1961Sw c1961Sw2 = new C1961Sw(3, (byte) 0);
            c1961Sw2.b = iMax;
            c1961Sw2.e = cArr;
            c1961Sw2.c = length;
            c1961Sw2.d = i4;
            this.e = c1961Sw2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > c1961Sw.b - c1961Sw.b()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            l(i, str, i2);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > c1961Sw.b()) {
            int iB = length2 - c1961Sw.b();
            int i9 = c1961Sw.b;
            do {
                i9 *= 2;
            } while (i9 - c1961Sw.b < iB);
            char[] cArr2 = new char[i9];
            AbstractC0450Ei.m((char[]) c1961Sw.e, cArr2, 0, 0, c1961Sw.c);
            int i10 = c1961Sw.b;
            int i11 = c1961Sw.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            AbstractC0450Ei.m((char[]) c1961Sw.e, cArr2, i13, i11, i12 + i11);
            c1961Sw.e = cArr2;
            c1961Sw.b = i9;
            c1961Sw.d = i13;
        }
        int i14 = c1961Sw.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) c1961Sw.e;
            AbstractC0450Ei.m(cArr3, cArr3, c1961Sw.d - i15, i8, i14);
            c1961Sw.c = i7;
            c1961Sw.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int iB2 = c1961Sw.b() + i7;
            int iB3 = c1961Sw.b() + i8;
            int i16 = c1961Sw.d;
            char[] cArr4 = (char[]) c1961Sw.e;
            AbstractC0450Ei.m(cArr4, cArr4, c1961Sw.c, i16, iB2);
            c1961Sw.c += iB2 - i16;
            c1961Sw.d = iB3;
        } else {
            c1961Sw.d = c1961Sw.b() + i8;
            c1961Sw.c = i7;
        }
        str.getChars(0, str.length(), (char[]) c1961Sw.e, c1961Sw.c);
        c1961Sw.c = str.length() + c1961Sw.c;
    }

    public synchronized void m(int i) {
        int i2 = this.c - i;
        if (i2 < 0) {
            i2 = 0;
        }
        this.c = i2;
        while (true) {
            C8791wi c8791wi = (C8791wi) this.d;
            if (c8791wi.Q > this.c) {
                c8791wi.o();
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                C1961Sw c1961Sw = (C1961Sw) this.e;
                if (c1961Sw == null) {
                    return (String) this.d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.d, 0, this.b);
                sb.append((char[]) c1961Sw.e, 0, c1961Sw.c);
                char[] cArr = (char[]) c1961Sw.e;
                int i = c1961Sw.d;
                sb.append(cArr, i, c1961Sw.b - i);
                String str = (String) this.d;
                sb.append((CharSequence) str, this.c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C5294jf0(File file) {
        this.a = 4;
        this.d = file;
        this.e = new short[64000];
    }

    public C5294jf0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                break;
            case 2:
            default:
                this.a = 0;
                this.b = 0;
                this.c = 0;
                this.d = null;
                this.e = null;
                break;
            case 3:
                this.b = 6;
                this.d = new C8791wi();
                this.e = Q50.O;
                break;
        }
    }

    public C5294jf0(int i, int i2, PU pu, InterfaceC9308ye0 interfaceC9308ye0) {
        this.a = 2;
        this.d = interfaceC9308ye0;
        this.b = i;
        this.c = i2;
        this.e = pu;
    }
}
