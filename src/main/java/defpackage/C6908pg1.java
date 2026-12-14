package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: pg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6908pg1 {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0139Bi0 b;
    public int d;
    public long e;
    public long g;
    public long h;
    public long i;
    public long j;
    public final C8791wi c = new C8791wi();
    public long f = Long.MIN_VALUE;

    public C6908pg1(C2862aa1 c2862aa1, C8840wu c8840wu) {
        this.a = c2862aa1;
        this.b = c8840wu;
    }

    public final void a() {
        C5568kg1 c5568kg1 = (C5568kg1) this.c.o();
        this.d -= c5568kg1.b.length;
        if (c5568kg1.c == 3) {
            this.j = c5568kg1.a() + this.j;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(long j, String str, C6372ng1 c6372ng1) {
        C8791wi c8791wi = new C8791wi();
        C8791wi<C5568kg1> c8791wi2 = this.c;
        for (C5568kg1 c5568kg1 : c8791wi2) {
            if (c5568kg1.c == 3) {
                this.j = c5568kg1.a() + this.j;
                this.d -= c5568kg1.b.length;
            } else {
                c8791wi.h(c5568kg1);
            }
        }
        c8791wi2.clear();
        c8791wi2.addAll(c8791wi);
        f(j, str, c6372ng1);
        this.g = 0L;
        while ((!c8791wi2.isEmpty()) && ((C5568kg1) c8791wi2.first()).c == 1) {
            e();
        }
    }

    public final void c(byte[] bArr, long j, int i) {
        C5568kg1 c5568kg1 = new C5568kg1(bArr, j, i);
        C8791wi c8791wi = this.c;
        c8791wi.h(c5568kg1);
        this.d += bArr.length;
        if (i == 3) {
            this.h += (long) (bArr.length / 32);
        }
        while (this.d > 160000 && (!c8791wi.isEmpty())) {
            a();
        }
    }

    public final void d(int i) {
        for (C5568kg1 c5568kg1 : this.c) {
            if (c5568kg1.c == 2) {
                c5568kg1.c = i;
                if (i == 3) {
                    this.h = c5568kg1.a() + this.h;
                }
            }
        }
    }

    public final void e() {
        C5568kg1 c5568kg1 = (C5568kg1) this.c.o();
        this.d -= c5568kg1.b.length;
        if (c5568kg1.c == 3) {
            this.i = c5568kg1.a() + this.i;
        }
        this.a.k(c5568kg1.b);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public final void f(long j, String str, C6372ng1 c6372ng1) {
        long j2;
        long j3 = this.h;
        C8791wi c8791wi = this.c;
        if (j3 > 0) {
            if (c6372ng1 != null) {
                long j4 = c6372ng1.d;
                if (j4 > 0) {
                    j2 = c6372ng1.a - j4;
                } else {
                    j2 = -1;
                }
            } else {
                j2 = -1;
            }
            long j5 = this.i;
            long j6 = this.j;
            ArrayList arrayList = new ArrayList();
            for (Object obj : c8791wi) {
                if (((C5568kg1) obj).c == 3) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            long jA = 0;
            while (it.hasNext()) {
                jA = ((C5568kg1) it.next()).a() + jA;
            }
            long j7 = j - this.g;
            String str2 = "-";
            Object objValueOf = j2 < 0 ? "-" : Long.valueOf(j2);
            if (c6372ng1 != null && c6372ng1.b == 1) {
                str2 = c6372ng1.f > 0 ? "yes" : "no";
            }
            String str3 = str2;
            StringBuilder sbM = AbstractC0094Ax.m("GUARD gate hold outcome=", str, " held_ms=", j3);
            PU1.h(sbM, " sent_ms=", j5, " dropped_ms=");
            sbM.append(j6);
            PU1.h(sbM, " left_ms=", jA, " wait_ms=");
            sbM.append(j7);
            sbM.append(" lag_ms=");
            sbM.append(objValueOf);
            this.b.k(NK.h(sbM, " tie=", str3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : c8791wi) {
            if (((C5568kg1) obj2).c == 3) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        long jA2 = 0;
        while (it2.hasNext()) {
            jA2 += ((C5568kg1) it2.next()).a();
        }
        this.h = jA2;
        this.i = 0L;
        this.j = 0L;
    }
}
