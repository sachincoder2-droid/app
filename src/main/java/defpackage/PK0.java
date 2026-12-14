package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class PK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2801aL0 S;
    public final /* synthetic */ JK0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PK0(C2801aL0 c2801aL0, JK0 jk0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2801aL0;
        this.T = jk0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((PK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new PK0(this.S, this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x000a, B:6:0x001c, B:8:0x0028, B:11:0x002f, B:12:0x0032, B:14:0x0043, B:15:0x004f, B:17:0x0055, B:19:0x0064, B:21:0x0072, B:23:0x007e, B:24:0x0081, B:25:0x0084, B:29:0x0094, B:31:0x0098, B:32:0x00a0), top: B:38:0x000a }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5911ly1 c5911ly1;
        Object next;
        Gg3.i(obj);
        C2801aL0 c2801aL0 = this.S;
        Object obj2 = c2801aL0.b;
        JK0 jk0 = this.T;
        synchronized (obj2) {
            try {
                c2801aL0.e();
                String str = jk0.d;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String strQ0 = AbstractC5868ln2.q0(10, sb.toString());
                if (strQ0.length() >= 7) {
                    Iterator it = ((Iterable) c2801aL0.e.getValue()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        JK0 jk1 = (JK0) next;
                        if (jk1.b == jk0.b) {
                            String str2 = jk1.d;
                            StringBuilder sb2 = new StringBuilder();
                            int length2 = str2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                char cCharAt2 = str2.charAt(i2);
                                if (Character.isDigit(cCharAt2)) {
                                    sb2.append(cCharAt2);
                                }
                            }
                            if (AbstractC5868ln2.q0(10, sb2.toString()).equals(strQ0)) {
                                break;
                            }
                        }
                    }
                    JK0 jk2 = (JK0) next;
                    c5911ly1 = jk2 != null ? new C5911ly1(jk2, Boolean.FALSE) : new C5911ly1(C2801aL0.a(c2801aL0, jk0), Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5911ly1;
    }
}
