package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: kJ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5471kJ2 {
    public static final byte[] a;
    public static final C2558Yp0 b = AbstractC4480gc3.c(new String[0]);
    public static final C6026mO1 c;
    public static final C6971pv1 d;
    public static final TimeZone e;
    public static final LQ1 f;
    public static final String g;

    static {
        int i = 0;
        byte[] bArr = new byte[0];
        a = bArr;
        C0702Gt c0702Gt = new C0702Gt();
        c0702Gt.c0(bArr, 0, 0);
        long j = 0;
        c = new C6026mO1(null, j, c0702Gt, 1);
        c(j, j, j);
        C1849Ru[] c1849RuArr = {C7191qj1.l("efbbbf"), C7191qj1.l("feff"), C7191qj1.l("fffe"), C7191qj1.l("0000ffff"), C7191qj1.l("ffff0000")};
        ArrayList arrayList = new ArrayList(new C8523vi(c1849RuArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i2 = 0; i2 < 5; i2++) {
            C1849Ru c1849Ru = c1849RuArr[i2];
            arrayList2.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        ArrayList arrayListK = AbstractC6820pM.k(Arrays.copyOf(numArr, numArr.length));
        int i3 = 0;
        int i4 = 0;
        while (i3 < 5) {
            arrayListK.set(AbstractC6820pM.b(arrayList, c1849RuArr[i3]), Integer.valueOf(i4));
            i3++;
            i4++;
        }
        if (((C1849Ru) arrayList.get(0)).d() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
        int i5 = 0;
        while (i5 < arrayList.size()) {
            C1849Ru c1849Ru2 = (C1849Ru) arrayList.get(i5);
            int i6 = i5 + 1;
            int i7 = i6;
            while (i7 < arrayList.size()) {
                C1849Ru c1849Ru3 = (C1849Ru) arrayList.get(i7);
                c1849Ru3.getClass();
                if (!c1849Ru3.k(0, c1849Ru2, c1849Ru2.d())) {
                    break;
                }
                if (c1849Ru3.d() == c1849Ru2.d()) {
                    throw new IllegalArgumentException(("duplicate option: " + c1849Ru3).toString());
                }
                if (((Number) arrayListK.get(i7)).intValue() > ((Number) arrayListK.get(i5)).intValue()) {
                    arrayList.remove(i7);
                    arrayListK.remove(i7);
                } else {
                    i7++;
                }
            }
            i5 = i6;
        }
        C0702Gt c0702Gt2 = new C0702Gt();
        B93.e(0L, c0702Gt2, 0, arrayList, 0, arrayList.size(), arrayListK);
        int[] iArr = new int[(int) (c0702Gt2.P / ((long) 4))];
        while (!c0702Gt2.I()) {
            iArr[i] = c0702Gt2.readInt();
            i++;
        }
        d = new C6971pv1((C1849Ru[]) Arrays.copyOf(c1849RuArr, 5), iArr);
        e = TimeZone.getTimeZone("GMT");
        f = new LQ1("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = AbstractC5868ln2.Z(AbstractC5868ln2.X("okhttp3.", C4273fq1.class.getName()), "Client");
    }

    public static final boolean a(C5354jt0 c5354jt0, C5354jt0 c5354jt1) {
        return AbstractC2894ag3.b(c5354jt0.d, c5354jt1.d) && c5354jt0.e == c5354jt1.e && AbstractC2894ag3.b(c5354jt0.a, c5354jt1.a);
    }

    public static final int b(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null".toString());
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str.concat(" too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str.concat(" too small.").toString());
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!AbstractC2894ag3.b(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (AbstractC5868ln2.y(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, char c2, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int h(String str, char c2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return g(str, c2, i, i2);
    }

    public static final String i(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator comparator) {
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                int i = 0;
                while (true) {
                    if (i < strArr2.length) {
                        int i2 = i + 1;
                        try {
                            if (comparator.compare(str, strArr2[i]) == 0) {
                                return true;
                            }
                            i = i2;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            throw new NoSuchElementException(e2.getMessage());
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long k(GU1 gu1) {
        String strD = gu1.T.d("Content-Length");
        if (strD == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strD);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List l(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        return Collections.unmodifiableList(AbstractC6820pM.i(Arrays.copyOf(objArr2, objArr2.length)));
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (AbstractC2894ag3.c(cCharAt, 31) <= 0 || AbstractC2894ag3.c(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int n(int i, String str, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int o(int i, String str, int i2) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3--;
                }
            }
        }
        return i;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator comparator) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String str) {
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int r(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset s(InterfaceC2469Xt interfaceC2469Xt, Charset charset) {
        Charset charsetForName;
        int iD0 = interfaceC2469Xt.d0(d);
        if (iD0 == -1) {
            return charset;
        }
        if (iD0 == 0) {
            return StandardCharsets.UTF_8;
        }
        if (iD0 == 1) {
            return StandardCharsets.UTF_16BE;
        }
        if (iD0 == 2) {
            return StandardCharsets.UTF_16LE;
        }
        if (iD0 == 3) {
            Charset charset2 = SD.a;
            charsetForName = SD.e;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32BE");
                SD.e = charsetForName;
            }
        } else {
            if (iD0 != 4) {
                throw new AssertionError();
            }
            Charset charset3 = SD.a;
            charsetForName = SD.d;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32LE");
                SD.d = charsetForName;
            }
        }
        return charsetForName;
    }

    public static final int t(InterfaceC2469Xt interfaceC2469Xt) {
        return (interfaceC2469Xt.readByte() & 255) | ((interfaceC2469Xt.readByte() & 255) << 16) | ((interfaceC2469Xt.readByte() & 255) << 8);
    }

    public static final boolean u(InterfaceC6656oj2 interfaceC6656oj2, int i, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        long jC = interfaceC6656oj2.f().e() ? interfaceC6656oj2.f().c() - jNanoTime : Long.MAX_VALUE;
        interfaceC6656oj2.f().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            C0702Gt c0702Gt = new C0702Gt();
            while (interfaceC6656oj2.X(c0702Gt, 8192L) != -1) {
                c0702Gt.c();
            }
            if (jC == Long.MAX_VALUE) {
                interfaceC6656oj2.f().a();
            } else {
                interfaceC6656oj2.f().d(jNanoTime + jC);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                interfaceC6656oj2.f().a();
            } else {
                interfaceC6656oj2.f().d(jNanoTime + jC);
            }
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                interfaceC6656oj2.f().a();
            } else {
                interfaceC6656oj2.f().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final C2558Yp0 v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2454Xp0 c2454Xp0 = (C2454Xp0) it.next();
            String strP = c2454Xp0.a.p();
            String strP2 = c2454Xp0.b.p();
            arrayList.add(strP);
            arrayList.add(AbstractC5868ln2.s0(strP2).toString());
        }
        return new C2558Yp0((String[]) arrayList.toArray(new String[0]));
    }

    public static final String w(C5354jt0 c5354jt0, boolean z) {
        int i;
        String str = c5354jt0.d;
        if (AbstractC5868ln2.x(str, ":", false)) {
            str = "[" + str + ']';
        }
        int i2 = c5354jt0.e;
        if (!z) {
            String str2 = c5354jt0.a;
            if (str2.equals("http")) {
                i = 80;
            } else {
                i = str2.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return str;
            }
        }
        return str + ':' + i2;
    }

    public static final List x(List list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static final int y(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Reader.READ_DONE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static final String z(int i, String str, int i2) {
        int iN = n(i, str, i2);
        return str.substring(iN, o(iN, str, i2));
    }
}
