package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Ts1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2051Ts1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ File U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2051Ts1(Context context, File file, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = file;
        this.V = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2051Ts1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2051Ts1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object c0700Gs1;
        String str;
        Object c0700Gs2;
        Object nu1;
        C2051Ts1 c2051Ts1 = this;
        XU xu = XU.O;
        int i = c2051Ts1.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return obj;
        }
        Gg3.i(obj);
        C2363Ws1 c2363Ws1 = C2363Ws1.a;
        File fileM = C2363Ws1.m(c2051Ts1.T);
        InterfaceC0555Fi0 interfaceC0555Fi0 = c2051Ts1.V;
        c2051Ts1.S = 1;
        String str2 = "";
        File file = c2051Ts1.U;
        InterfaceC0492Es1 interfaceC0492Es1N = C2363Ws1.n(file);
        if (interfaceC0492Es1N instanceof C0388Ds1) {
            C0388Ds1 c0388Ds1 = (C0388Ds1) interfaceC0492Es1N;
            if (fileM.isDirectory() || fileM.mkdirs()) {
                long usableSpace = fileM.getUsableSpace();
                C7325rE1 c7325rE1 = c0388Ds1.a;
                long j = c7325rE1.g;
                if (usableSpace < j + 20971520) {
                    c0700Gs1 = new C0700Gs1(2, AbstractC2951au1.f(ZO2.a(j), "need ", " MB"));
                } else {
                    StringBuilder sb = new StringBuilder();
                    String str3 = c7325rE1.a;
                    File file2 = new File(fileM, NK.h(sb, str3, ".importing"));
                    File file3 = new File(fileM, str3);
                    AbstractC3946ed0.h(file2);
                    try {
                        try {
                            byte[] bArr = new byte[65536];
                            Iterator it = AbstractC6552oM.d0(new C7058qE1("", "bundle.json", new File(file, "bundle.json").length()), c7325rE1.c).iterator();
                            long j2 = 0;
                            while (it.hasNext()) {
                                C7058qE1 c7058qE1 = (C7058qE1) it.next();
                                String str4 = c7058qE1.b;
                                File file4 = new File(file, str4);
                                File file5 = new File(file2, str4);
                                Iterator it2 = it;
                                str = str2;
                                try {
                                    if (AbstractC8011tn2.u(file5.getCanonicalPath(), file2.getCanonicalPath() + File.separator, false)) {
                                        File parentFile = file5.getParentFile();
                                        if (parentFile != null) {
                                            parentFile.mkdirs();
                                        }
                                        try {
                                            FileInputStream fileInputStream = new FileInputStream(file4);
                                            try {
                                                FileOutputStream fileOutputStream = new FileOutputStream(file5);
                                                long j3 = 0;
                                                while (true) {
                                                    try {
                                                        AbstractC7981tg3.g(c2051Ts1.P);
                                                        int i2 = fileInputStream.read(bArr);
                                                        if (i2 < 0) {
                                                            break;
                                                        }
                                                        fileOutputStream.write(bArr, 0, i2);
                                                        byte[] bArr2 = bArr;
                                                        long j4 = i2;
                                                        j3 += j4;
                                                        long j5 = j2 + j4;
                                                        j2 = j5;
                                                        interfaceC0555Fi0.j(new Long(j5), new Long(c7325rE1.g));
                                                        c2051Ts1 = this;
                                                        bArr = bArr2;
                                                        c7325rE1 = c7325rE1;
                                                    } catch (Throwable th) {
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th2) {
                                                            AbstractC8254uh3.a(fileOutputStream, th);
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                                byte[] bArr3 = bArr;
                                                C7325rE1 c7325rE2 = c7325rE1;
                                                fileOutputStream.flush();
                                                try {
                                                    fileOutputStream.getFD().sync();
                                                } catch (Throwable unused) {
                                                }
                                                AbstractC8254uh3.a(fileOutputStream, null);
                                                AbstractC8254uh3.a(fileInputStream, null);
                                                if (c7058qE1.a.length() > 0) {
                                                    long j6 = c7058qE1.c;
                                                    if (j3 != j6) {
                                                        AbstractC3946ed0.h(file2);
                                                        c0700Gs1 = new C0700Gs1(4, str4 + " is " + j3 + " bytes, the bundle says " + j6);
                                                    }
                                                }
                                                c2051Ts1 = this;
                                                bArr = bArr3;
                                                it = it2;
                                                str2 = str;
                                                c7325rE1 = c7325rE2;
                                            } catch (Throwable th3) {
                                                try {
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    AbstractC8254uh3.a(fileInputStream, th3);
                                                    throw th4;
                                                }
                                            }
                                        } catch (SecurityException unused2) {
                                            AbstractC3946ed0.h(file2);
                                            c0700Gs1 = new C0700Gs1(3, str4);
                                        }
                                    } else {
                                        AbstractC3946ed0.h(file2);
                                        c0700Gs1 = new C0700Gs1(1, "a path leaves the pack");
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    AbstractC3946ed0.h(file2);
                                    String message = e.getMessage();
                                    String lowerCase = (message == null ? str : message).toLowerCase(Locale.ROOT);
                                    if (AbstractC5868ln2.x(lowerCase, "enospc", false) || AbstractC5868ln2.x(lowerCase, "no space", false)) {
                                        c0700Gs2 = new C0700Gs1(2, e.getClass().getSimpleName());
                                    } else {
                                        c0700Gs2 = (AbstractC5868ln2.x(lowerCase, "eacces", false) || AbstractC5868ln2.x(lowerCase, "permission", false)) ? new C0700Gs1(3, e.getClass().getSimpleName()) : new C0700Gs1(5, e.getClass().getSimpleName());
                                    }
                                    c0700Gs1 = c0700Gs2;
                                }
                            }
                            AbstractC3946ed0.h(file3);
                            if (file2.renameTo(file3)) {
                                InterfaceC0492Es1 interfaceC0492Es1N2 = C2363Ws1.n(file3);
                                C0388Ds1 c0388Ds2 = interfaceC0492Es1N2 instanceof C0388Ds1 ? (C0388Ds1) interfaceC0492Es1N2 : null;
                                if (c0388Ds2 == null) {
                                    c0700Gs1 = new C0700Gs1(5, "the copy is not whole");
                                } else {
                                    try {
                                        nu1 = Boolean.valueOf(AbstractC3946ed0.h(file));
                                    } catch (Throwable th5) {
                                        nu1 = new NU1(th5);
                                    }
                                    Object obj2 = Boolean.FALSE;
                                    if (nu1 instanceof NU1) {
                                        nu1 = obj2;
                                    }
                                    boolean z = ((Boolean) nu1).booleanValue() && !file.exists();
                                    C7325rE1 c7325rE3 = c0388Ds2.a;
                                    String str5 = c7325rE3.a;
                                    A12 a12 = ZO2.a;
                                    StringBuilder sbM = AbstractC0094Ax.m("TTS-LOCAL plain pack ", str5, " imported mb=", ZO2.a(c7325rE3.g));
                                    sbM.append(" source_removed=");
                                    sbM.append(z);
                                    C2363Ws1.s(sbM.toString());
                                    c0700Gs2 = new C0596Fs1(new C0908Is1(c7325rE3, file3), z);
                                    c0700Gs1 = c0700Gs2;
                                }
                            } else {
                                AbstractC3946ed0.h(file2);
                                c0700Gs1 = new C0700Gs1(5, "could not move the pack into place");
                            }
                        } catch (CancellationException e2) {
                            AbstractC3946ed0.h(file2);
                            throw e2;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        str = str2;
                    }
                }
            } else {
                c0700Gs1 = new C0700Gs1(5, "cannot create the folder");
            }
        } else if (interfaceC0492Es1N instanceof C0284Cs1) {
            c0700Gs1 = new C0700Gs1(3, ((C0284Cs1) interfaceC0492Es1N).a);
        } else if (interfaceC0492Es1N instanceof C9638zs1) {
            c0700Gs1 = new C0700Gs1(1, AbstractC0094Ax.e(((C9638zs1) interfaceC0492Es1N).b.size(), " files missing"));
        } else {
            if (!(interfaceC0492Es1N.equals(C0076As1.a) ? true : interfaceC0492Es1N.equals(C0180Bs1.a))) {
                throw new C6288nN();
            }
            c0700Gs1 = new C0700Gs1(1, "no usable bundle.json");
        }
        return c0700Gs1 == xu ? xu : c0700Gs1;
    }
}
