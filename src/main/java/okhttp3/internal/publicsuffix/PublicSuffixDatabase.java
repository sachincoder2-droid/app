package okhttp3.internal.publicsuffix;

import defpackage.AbstractC1329Mu;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC5868ln2;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC6951pq1;
import defpackage.AbstractC8254uh3;
import defpackage.C0554Fi;
import defpackage.C2217Vi;
import defpackage.C30;
import defpackage.C3349cO1;
import defpackage.C5071ip0;
import defpackage.D30;
import defpackage.PB2;
import defpackage.Q50;
import defpackage.UF0;
import defpackage.X42;
import defpackage.Z42;
import defpackage.ZE1;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "UF0", "okhttp"}, k = 1, mv = {1, 8, 0})
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = Collections.singletonList("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'.'}, 0, 6);
        return AbstractC2894ag3.b(AbstractC6552oM.R(listD0), "") ? AbstractC6552oM.E(listD0) : listD0;
    }

    public final String a(String str) {
        String strG;
        String strG2;
        String strG3;
        List listD0;
        int size;
        int size2;
        List listC = c(IDN.toUnicode(str));
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        ZE1 ze1 = ZE1.a;
                        ZE1.a.getClass();
                        ZE1.i(5, "Failed to read public suffix list", e2);
                        if (z) {
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i = 0; i < size3; i++) {
            bArr[i] = ((String) listC.get(i)).getBytes(StandardCharsets.UTF_8);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strG = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                bArr2 = null;
            }
            strG = UF0.g(bArr2, bArr, i2);
            if (strG != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strG2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strG2 = null;
                break;
            }
            bArr3[i3] = e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                bArr4 = null;
            }
            strG2 = UF0.g(bArr4, bArr3, i3);
            if (strG2 != null) {
                break;
            }
            i3++;
        }
        if (strG2 == null) {
            strG3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strG3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                bArr5 = null;
            }
            strG3 = UF0.g(bArr5, bArr, i5);
            if (strG3 != null) {
                break;
            }
            i5++;
        }
        if (strG3 != null) {
            listD0 = AbstractC5868ln2.d0("!".concat(strG3), new char[]{'.'}, 0, 6);
        } else if (strG == null && strG2 == null) {
            listD0 = f;
        } else {
            List listD1 = Q50.O;
            List listD2 = strG != null ? AbstractC5868ln2.d0(strG, new char[]{'.'}, 0, 6) : listD1;
            if (strG2 != null) {
                listD1 = AbstractC5868ln2.d0(strG2, new char[]{'.'}, 0, 6);
            }
            listD0 = listD2.size() > listD1.size() ? listD2 : listD1;
        }
        if (listC.size() == listD0.size() && ((String) listD0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listD0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listD0.size();
        } else {
            size = listC.size();
            size2 = listD0.size() + 1;
        }
        int i6 = size - size2;
        X42 c0554Fi = new C0554Fi(c(str), 1);
        if (i6 < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Requested element count ", i6, " is less than zero.").toString());
        }
        if (i6 != 0) {
            c0554Fi = c0554Fi instanceof D30 ? ((D30) c0554Fi).b(i6) : new C30(c0554Fi, i6, 0);
        }
        return Z42.i(c0554Fi, ".", null, 62);
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                this.b.countDown();
                return;
            }
            Logger logger = AbstractC6951pq1.a;
            C3349cO1 c3349cO1 = new C3349cO1(new C5071ip0(new C2217Vi(1, resourceAsStream, new PB2())));
            try {
                long j = c3349cO1.readInt();
                c3349cO1.i0(j);
                byte[] bArrH = c3349cO1.P.H(j);
                long j2 = c3349cO1.readInt();
                c3349cO1.i0(j2);
                byte[] bArrH2 = c3349cO1.P.H(j2);
                AbstractC8254uh3.a(c3349cO1, null);
                synchronized (this) {
                    this.c = bArrH;
                    this.d = bArrH2;
                }
                this.b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(c3349cO1, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.b.countDown();
            throw th3;
        }
    }
}
