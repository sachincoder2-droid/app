package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Kt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1120Kt1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final List f;
    public final C3208br2 g;
    public final C3639dU h;
    public final AtomicBoolean i;
    public volatile int j;
    public volatile C2020Tk2 k;
    public volatile long l;
    public volatile long m;
    public volatile long n;

    public AbstractC1120Kt1(String str, String str2, String str3, String str4, List list, List list2, int i) {
        list = (i & 16) != 0 ? Q50.O : list;
        list2 = (i & 32) != 0 ? null : list2;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = list2 == null ? AbstractC6820pM.i("model.onnx", "pieces.tsv", str3) : list2;
        this.g = new C3208br2(EZ0.o0);
        this.h = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.i = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:98|62|(1:104)(1:65)) */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0147  */
    /* JADX WARN: Code duplicated, block: B:65:0x0175  */
    /* JADX WARN: Code duplicated, block: B:69:0x0185  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:95:0x025b  */
    /* JADX WARN: Code duplicated, block: B:97:0x026b  */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01dc, code lost:
    
        r15 = r1;
        r1 = r3;
        r3 = r6;
        r6 = r0;
        r0 = r12;
        r11 = r8;
        r19 = r10;
        r10 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x025b -> B:96:0x0264). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.AbstractC1120Kt1 r20, java.lang.String r21, java.io.File r22, long r23, java.lang.String r25, defpackage.InterfaceC4174fU r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC1120Kt1.a(Kt1, java.lang.String, java.io.File, long, java.lang.String, fU):java.lang.Object");
    }

    public static final String b(AbstractC1120Kt1 abstractC1120Kt1, String str) {
        C4273fq1 c4273fq1 = (C4273fq1) abstractC1120Kt1.g.getValue();
        KT1 kt1F = AbstractC6494o8.f(str);
        kt1F.c.g("Cache-Control", "no-cache");
        GU1 gu1F = c4273fq1.b(kt1F.a()).f();
        try {
            if (!gu1F.c()) {
                throw new IOException("HTTP " + gu1F.R);
            }
            C6026mO1 c6026mO1 = gu1F.U;
            if (c6026mO1 == null) {
                throw new IOException("empty body");
            }
            String strY = c6026mO1.y();
            AbstractC8254uh3.a(gu1F, null);
            return strY;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(gu1F, th);
                throw th2;
            }
        }
    }

    public static String i(File file) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i < 0) {
                    AbstractC8254uh3.a(fileInputStream, null);
                    return AbstractC0450Ei.D(messageDigest.digest(), "", null, null, C0880Il1.r0, 30);
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final File c(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), this.b);
    }

    public final void d(Context context, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0) {
        Context applicationContext = context.getApplicationContext();
        if (z) {
            this.j = 0;
        }
        if (this.j >= 2 || !this.i.compareAndSet(false, true)) {
            return;
        }
        this.j++;
        this.l = 0L;
        this.m = 0L;
        this.k = AbstractC5030if3.f(this.h, null, 0, new C0912It1(this, applicationContext, interfaceC0035Ai0, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    public final void e(String str, File file, long j, C1016Jt1 c1016Jt1) {
        char c;
        Long lK;
        String string;
        long length = file.length();
        if (length <= 0 || j <= 0 || length >= j) {
            length = 0;
        }
        KT1 kt1F = AbstractC6494o8.f(str);
        if (length > 0) {
            kt1F.c.g("Range", AbstractC2951au1.f(length, "bytes=", "-"));
        }
        GU1 gu1F = ((C4273fq1) this.g.getValue()).b(kt1F.a()).f();
        try {
            if (gu1F.R == 416) {
                file.delete();
                throw new IOException("HTTP 416");
            }
            if (!gu1F.c()) {
                throw new IOException("HTTP " + gu1F.R);
            }
            C6026mO1 c6026mO1 = gu1F.U;
            if (c6026mO1 == null) {
                throw new IOException("empty body");
            }
            int i = gu1F.R;
            String strD = gu1F.T.d("Content-Range");
            if (strD == null) {
                strD = null;
            }
            boolean z = true;
            if (length <= 0 || i != 206) {
                c = 2;
            } else {
                if (strD == null || (string = AbstractC5868ln2.s0(strD).toString()) == null || !AbstractC8011tn2.u(string, "bytes ", true)) {
                    lK = null;
                } else {
                    String strSubstring = string.substring(6);
                    lK = AbstractC7743sn2.k(AbstractC5868ln2.s0(AbstractC5868ln2.l0(strSubstring, '-', strSubstring)).toString());
                }
                if (lK != null && lK.longValue() == length) {
                    c = 1;
                } else {
                    c = 2;
                }
            }
            if (c != 1) {
                z = false;
            }
            if (length > 0) {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c(this.d + " fetch " + file.getName() + " resume from=" + length + " " + (z ? "appended" : "server sent it whole"));
            }
            InputStream inputStreamC = c6026mO1.c();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, z);
                try {
                    byte[] bArr = new byte[65536];
                    long j2 = z ? length : 0L;
                    while (true) {
                        AbstractC7981tg3.g(c1016Jt1.P);
                        int i2 = inputStreamC.read(bArr);
                        if (i2 < 0) {
                            AbstractC8254uh3.a(fileOutputStream, null);
                            AbstractC8254uh3.a(inputStreamC, null);
                            AbstractC8254uh3.a(gu1F, null);
                            return;
                        } else {
                            fileOutputStream.write(bArr, 0, i2);
                            j2 += (long) i2;
                            this.l = this.n + j2;
                        }
                        try {
                            throw th;
                        } catch (Throwable th) {
                            AbstractC8254uh3.a(inputStreamC, th);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC8254uh3.a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                AbstractC8254uh3.a(gu1F, th5);
                throw th6;
            }
        }
    }

    public final String f(Context context) {
        Object nu1;
        try {
            nu1 = AbstractC5868ln2.s0(AbstractC3946ed0.m(new File(c(context), ".ok"))).toString();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        return (String) nu1;
    }

    public final boolean g(Context context) {
        if (new File(c(context), ".ok").isFile()) {
            List list = this.f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!new File(c(context), (String) it.next()).isFile()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final Integer h() {
        long j = this.m;
        if (!this.i.get() || j <= 0) {
            return null;
        }
        return Integer.valueOf(AbstractC9316yf3.i((int) ((this.l * ((long) 100)) / j), 0, 99));
    }
}
