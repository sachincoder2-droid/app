package defpackage;

import java.io.File;

/* JADX INFO: renamed from: d6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3539d6 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3539d6 c3539d6 = (C3539d6) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3539d6.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3539d6(2, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        Gg3.i(obj);
        while (true) {
            try {
                StringBuilder sb = new StringBuilder();
                int i = 0;
                while (i < 256 && (str = (String) AbstractC3806e6.b.poll()) != null) {
                    AbstractC3806e6.c.decrementAndGet();
                    sb.append(AbstractC5993mG0.a(str));
                    i++;
                }
                if (i == 0) {
                    break;
                }
                File file = AbstractC3806e6.a;
                String string = sb.toString();
                File file2 = AbstractC3806e6.a;
                if (file2 != null) {
                    try {
                        if (file2.length() > 200000) {
                            try {
                                try {
                                    String strM = AbstractC3946ed0.m(file2);
                                    int length = strM.length() - 100000;
                                    if (length < 0) {
                                        length = 0;
                                    }
                                    int iK = AbstractC5868ln2.K(strM, '\n', length, false, 4);
                                    if (iK >= 0) {
                                        length = iK + 1;
                                    }
                                    AbstractC3946ed0.q(file2, strM.substring(length));
                                } catch (Exception unused) {
                                    AbstractC3946ed0.q(file2, "");
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                        AbstractC3946ed0.f(file2, string);
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th) {
                AbstractC3806e6.d.set(false);
                if (!AbstractC3806e6.b.isEmpty()) {
                    AbstractC3806e6.a();
                }
                throw th;
            }
        }
        AbstractC3806e6.d.set(false);
        if (!AbstractC3806e6.b.isEmpty()) {
            AbstractC3806e6.a();
        }
        return UG2.a;
    }
}
