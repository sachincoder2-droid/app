package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: Iz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0934Iz implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ RunnableC0934Iz(int i, long j, Object obj, Object obj2, Object obj3) {
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = j;
        this.S = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C9266yU2 c9266yU2;
        Object nu1;
        String string;
        C7485rq0 c7485rq0;
        C6682oq0 c6682oq0;
        switch (this.O) {
            case 0:
                C1038Jz c1038Jz = (C1038Jz) this.Q;
                Context context = c1038Jz.i;
                Executor executor = (Executor) this.R;
                executor.execute(new RunnableC6981py(1, this.P, c1038Jz, context, executor, (C3229bx) this.S));
                break;
            case 1:
                C1954Su0 c1954Su0 = (C1954Su0) this.Q;
                AU2 au2 = (AU2) this.R;
                long j = this.P;
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.S;
                long jLongValue = ((Number) c1954Su0.c.a()).longValue();
                if (c1954Su0.V || c1954Su0.W) {
                    z = true;
                    c9266yU2 = new C9266yU2(null, "closed");
                } else {
                    C5230jQ1 c5230jQ1 = new C5230jQ1();
                    c5230jQ1.O = au2.c;
                    byte[] bArr = new byte[au2.g];
                    int i = 0;
                    for (C9534zU2 c9534zU2 : au2.a) {
                        byte[] bArr2 = c9534zU2.a;
                        int i2 = c9534zU2.b;
                        System.arraycopy(bArr2, 0, bArr, i, i2);
                        i += i2;
                    }
                    C1850Ru0 c1850Ru0L = c1954Su0.l(bArr, true, new A1(c5230jQ1, au2, c1954Su0, 26));
                    int iD = c1850Ru0L != null ? Ue3.d(c1850Ru0L.a, c1850Ru0L.b, c1850Ru0L.c, c1954Su0.N.e()) : 0;
                    String str = c1850Ru0L != null ? c1850Ru0L.a : null;
                    float f = c1850Ru0L != null ? c1850Ru0L.b : 0.0f;
                    int i3 = c5230jQ1.O;
                    if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
                        z = true;
                        c9266yU2 = new C9266yU2(null, "failed");
                    } else {
                        if (string.length() == 0) {
                            c9266yU2 = new C9266yU2(null, "empty");
                        } else if (iD != 1) {
                            c9266yU2 = new C9266yU2(null, iD != 0 ? AbstractC0707Gu0.i(iD) : "failed");
                        } else if (i3 > 0) {
                            c9266yU2 = new C9266yU2(null, "unsure");
                        } else {
                            String str2 = au2.d;
                            int length = str2.length();
                            boolean z2 = false;
                            int i4 = 0;
                            for (int i5 = 0; i5 < length; i5++) {
                                if (Qg3.j(str2.charAt(i5))) {
                                    z2 = false;
                                } else if (!z2) {
                                    i4++;
                                    z2 = true;
                                }
                            }
                            z = true;
                            int length2 = string.length();
                            boolean z3 = false;
                            int i6 = 0;
                            for (int i7 = 0; i7 < length2; i7++) {
                                if (Qg3.j(string.charAt(i7))) {
                                    z3 = false;
                                } else if (!z3) {
                                    i6++;
                                    z3 = true;
                                }
                            }
                            double d = i6;
                            double d2 = i4;
                            c9266yU2 = d < 0.6d * d2 ? new C9266yU2(null, "fewer") : (d >= d2 * 0.85d || f >= 0.7f) ? new C9266yU2(string, "whole") : new C9266yU2(null, "fewer_unsure");
                        }
                        z = true;
                    }
                }
                C9266yU2 c9266yU3 = c9266yU2;
                try {
                    String str3 = c9266yU3.a;
                    if (str3 == null) {
                        str3 = au2.d;
                    }
                    nu1 = (Boolean) interfaceC0139Bi0.k(str3);
                    nu1.getClass();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                boolean zBooleanValue = ((Boolean) nu1).booleanValue();
                String str4 = c9266yU3.a;
                boolean z4 = (str4 == null || !zBooleanValue) ? false : z;
                InterfaceC0139Bi0 interfaceC0139Bi1 = c1954Su0.b;
                String str5 = z4 ? "whole" : "joined";
                int i8 = au2.b;
                int i9 = au2.c;
                String str6 = (str4 == null || zBooleanValue) ? c9266yU3.b : "late";
                boolean z5 = (!z4 || AbstractC2894ag3.b(str4, au2.d)) ? false : z;
                long j2 = au2.e;
                String str7 = c9266yU3.a;
                if (str7 == null) {
                    str7 = au2.d;
                }
                int length3 = str7.length();
                long jLongValue2 = ((Number) c1954Su0.c.a()).longValue() - jLongValue;
                long j3 = jLongValue - j;
                long j4 = au2.f;
                StringBuilder sbL = AbstractC1329Mu.l("STT turn=", i8, str5, " frags=", " unsure=");
                AbstractC0094Ax.s(i9, " why=", str6, " changed=", sbL);
                sbL.append(z5);
                sbL.append(" clip_ms=");
                sbL.append(j2);
                sbL.append(" chars=");
                sbL.append(length3);
                sbL.append(" ms=");
                sbL.append(jLongValue2);
                PU1.h(sbL, " waited_ms=", j3, " expected_ms=");
                sbL.append(j4);
                interfaceC0139Bi1.k(sbL.toString());
                break;
            default:
                Future future = (Future) this.Q;
                try {
                    c7485rq0 = future.isDone() ? (C7485rq0) future.get() : null;
                } catch (Throwable unused) {
                }
                if (c7485rq0 != null) {
                    InterfaceC0139Bi0 interfaceC0139Bi2 = AbstractC7753sq0.a;
                    List listSingletonList = Collections.singletonList(c7485rq0);
                    ((C6388nj2) this.R).getClass();
                    C6269nI0 c6269nI0 = C6388nj2.g;
                    if (c6269nI0 == null || (c6682oq0 = c6269nI0.g) == null) {
                        c6682oq0 = AbstractC7753sq0.b;
                    }
                    C6950pq0 c6950pq0A = AbstractC7753sq0.a(listSingletonList, false, true, c6682oq0);
                    if (c6950pq0A != null) {
                        AbstractC7753sq0.e.b(c6950pq0A, this.P);
                        ((InterfaceC0139Bi0) this.S).k("HASI over_her " + c6950pq0A + " level_db=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c7485rq0.e)}, 1)));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0934Iz(Future future, long j, C5491kO2 c5491kO2) {
        this.O = 2;
        C6388nj2 c6388nj2 = C6388nj2.a;
        this.Q = future;
        this.R = c6388nj2;
        this.P = j;
        this.S = c5491kO2;
    }
}
