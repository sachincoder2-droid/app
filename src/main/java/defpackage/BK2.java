package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class BK2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ File V;
    public final /* synthetic */ long W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC0555Fi0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BK2(String str, String str2, File file, long j, String str3, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = str2;
        this.V = file;
        this.W = j;
        this.X = str3;
        this.Y = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BK2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        BK2 bk2 = new BK2(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
        bk2.S = obj;
        return bk2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws NoSuchAlgorithmException {
        boolean zEquals;
        InputStream inputStream;
        int i = 0;
        Gg3.i(obj);
        WU wu = (WU) this.S;
        C3208br2 c3208br2 = CK2.a;
        String str = this.T;
        String string = AbstractC5868ln2.s0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.X("http://", AbstractC5868ln2.X("https://", AbstractC5868ln2.s0(this.U).toString().toLowerCase(locale))), '/');
        if (strV0.length() != 0 && AbstractC8011tn2.u(lowerCase, "https://", false)) {
            String strX = AbstractC5868ln2.X("https://", lowerCase);
            String strL0 = AbstractC5868ln2.l0(strX, '/', strX);
            zEquals = AbstractC5868ln2.l0(strL0, ':', strL0).equals(strV0);
        } else {
            zEquals = false;
        }
        if (!zEquals) {
            return new C9226yK2(5, str);
        }
        File file = this.V;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File parentFile2 = file.getParentFile();
        long usableSpace = parentFile2 != null ? parentFile2.getUsableSpace() : Long.MAX_VALUE;
        long j = this.W;
        if (usableSpace < 20971520 + j) {
            return new C9226yK2(3, AbstractC2951au1.f(j / ((long) 1000000), "need ", " MB"));
        }
        File file2 = new File(file.getParentFile(), AbstractC3708dj.j(file.getName(), ".part"));
        file2.delete();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            C4273fq1 c4273fq1 = (C4273fq1) CK2.a.getValue();
            KT1 kt1 = new KT1();
            kt1.f(str);
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.Y;
            try {
                Throwable th = null;
                if (!gu1F.c()) {
                    C9226yK2 c9226yK2 = new C9226yK2(2, "HTTP " + gu1F.R);
                    AbstractC8254uh3.a(gu1F, null);
                    return c9226yK2;
                }
                C6026mO1 c6026mO1 = gu1F.U;
                if (c6026mO1 == null) {
                    C9226yK2 c9226yK3 = new C9226yK2(2, "empty body");
                    AbstractC8254uh3.a(gu1F, null);
                    return c9226yK3;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    InputStream inputStreamC = c6026mO1.c();
                    try {
                        byte[] bArr = new byte[65536];
                        long j2 = j;
                        long j3 = 0;
                        while (true) {
                            AbstractC7981tg3.g(wu.i());
                            int i2 = inputStreamC.read(bArr);
                            if (i2 < 0) {
                                long j4 = j2;
                                AbstractC8254uh3.a(inputStreamC, th);
                                fileOutputStream.flush();
                                try {
                                    fileOutputStream.getFD().sync();
                                } catch (Throwable unused) {
                                }
                                AbstractC8254uh3.a(fileOutputStream, null);
                                AbstractC8254uh3.a(gu1F, null);
                                String strD = AbstractC0450Ei.D(messageDigest.digest(), "", null, null, IF2.q0, 30);
                                C3208br2 c3208br3 = CK2.a;
                                int i3 = (j3 == j4 && this.X.equalsIgnoreCase(strD)) ? 0 : 4;
                                if (i3 == 0) {
                                    file.delete();
                                    if (!file2.renameTo(file)) {
                                        try {
                                            AbstractC3946ed0.g(file2, file, true, 4);
                                        } catch (Throwable unused2) {
                                        }
                                        file2.delete();
                                    }
                                    return file.length() != j4 ? new C9226yK2(4, "rename lost bytes") : new C9494zK2(file);
                                }
                                file2.delete();
                                return new C9226yK2(i3, "sha=" + AbstractC5868ln2.p0(12, strD) + " size=" + j3);
                            }
                            fileOutputStream.write(bArr, i, i2);
                            messageDigest.update(bArr, i, i2);
                            InputStream inputStream2 = inputStreamC;
                            j3 += (long) i2;
                            if (j3 > j2) {
                                try {
                                    file2.delete();
                                    C9226yK2 c9226yK4 = new C9226yK2(4, "larger than pinned");
                                    AbstractC8254uh3.a(inputStream2, null);
                                    AbstractC8254uh3.a(fileOutputStream, null);
                                    AbstractC8254uh3.a(gu1F, null);
                                    return c9226yK4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream = inputStream2;
                                }
                            } else {
                                inputStream = inputStream2;
                                try {
                                    long j5 = j2;
                                    interfaceC0555Fi0.j(new Long(j3), new Long(j5));
                                    j2 = j5;
                                    inputStreamC = inputStream;
                                    i = 0;
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            Throwable th4 = th;
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                AbstractC8254uh3.a(inputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = inputStreamC;
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        AbstractC8254uh3.a(fileOutputStream, th7);
                        throw th8;
                    }
                }
            } catch (Throwable th9) {
                try {
                    throw th9;
                } catch (Throwable th10) {
                    AbstractC8254uh3.a(gu1F, th9);
                    throw th10;
                }
            }
        } catch (IOException e) {
            file2.delete();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            String lowerCase2 = message.toLowerCase(Locale.ROOT);
            return (AbstractC5868ln2.x(lowerCase2, "enospc", false) || AbstractC5868ln2.x(lowerCase2, "no space", false)) ? new C9226yK2(3, e.getClass().getSimpleName()) : new C9226yK2(1, e.getClass().getSimpleName());
        } catch (CancellationException e2) {
            file2.delete();
            throw e2;
        }
    }
}
