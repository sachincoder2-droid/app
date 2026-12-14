package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: yn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9350yn1 extends C0282Cs {
    public final AbstractC2902ai1 b;
    public final C0355Dk0 c;
    public final C9252yR0 d;
    public AbstractC0472En1 e;
    public C7613sJ1 f;
    public boolean g;
    public boolean h;
    public boolean i;

    public C9350yn1(AbstractC2902ai1 abstractC2902ai1) {
        super(1);
        this.b = abstractC2902ai1;
        C0355Dk0 c0355Dk0 = new C0355Dk0();
        c0355Dk0.b = new long[2];
        this.c = c0355Dk0;
        this.d = new C9252yR0(2);
        this.h = true;
        this.i = true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0238  */
    /* JADX WARN: Code duplicated, block: B:117:0x0240  */
    /* JADX WARN: Code duplicated, block: B:122:0x024b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0253  */
    /* JADX WARN: Code duplicated, block: B:144:0x029e  */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [ai1] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.C0282Cs
    public final boolean a(C9252yR0 c9252yR0, InterfaceC7876tI0 interfaceC7876tI0, C7416rb c7416rb, boolean z) {
        C9252yR0 c9252yR1;
        C0355Dk0 c0355Dk0;
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        C7613sJ1 c7613sJ1;
        int i;
        boolean zA = super.a(c9252yR0, interfaceC7876tI0, c7416rb, z);
        ?? B = this.b;
        if (!B.a0) {
            return true;
        }
        ?? c8266uk1 = 0;
        while (B != 0) {
            if (B instanceof CJ1) {
                this.e = S03.f((CJ1) B, 16);
            } else if ((B.Q & 16) != 0 && (B instanceof AbstractC5260jY)) {
                AbstractC2902ai1 abstractC2902ai1 = ((AbstractC5260jY) B).c0;
                int i2 = 0;
                B = B;
                c8266uk1 = c8266uk1;
                while (abstractC2902ai1 != null) {
                    if ((abstractC2902ai1.Q & 16) != 0) {
                        i2++;
                        c8266uk1 = c8266uk1;
                        if (i2 == 1) {
                            B = abstractC2902ai1;
                        } else {
                            if (c8266uk1 == 0) {
                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                            }
                            if (B != 0) {
                                c8266uk1.c(B);
                                B = 0;
                            }
                            c8266uk1.c(abstractC2902ai1);
                        }
                    }
                    abstractC2902ai1 = abstractC2902ai1.T;
                    B = B;
                    c8266uk1 = c8266uk1;
                }
                if (i2 == 1) {
                }
            }
            B = S03.b(c8266uk1);
        }
        int iE = c9252yR0.e();
        int i3 = 0;
        while (true) {
            c9252yR1 = this.d;
            c0355Dk0 = this.c;
            if (i3 >= iE) {
                break;
            }
            long jB = c9252yR0.b(i3);
            C9489zJ1 c9489zJ1 = (C9489zJ1) c9252yR0.f(i3);
            if (c0355Dk0.b(jB)) {
                long j = c9489zJ1.g;
                if (C1935Sp1.g(j)) {
                    long j2 = c9489zJ1.c;
                    if (C1935Sp1.g(j2)) {
                        List list = c9489zJ1.k;
                        Q50 q50 = Q50.O;
                        if (list == null) {
                            list = q50;
                        }
                        ArrayList arrayList = new ArrayList(list.size());
                        List list2 = c9489zJ1.k;
                        if (list2 == null) {
                            list2 = q50;
                        }
                        int size = list2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            int i5 = size;
                            C1834Rq0 c1834Rq0 = (C1834Rq0) list2.get(i4);
                            long j3 = jB;
                            long j4 = c1834Rq0.b;
                            if (C1935Sp1.g(j4)) {
                                arrayList.add(new C1834Rq0(c1834Rq0.a, this.e.h1(interfaceC7876tI0, j4), c1834Rq0.c));
                            }
                            i4++;
                            i3 = i3;
                            list2 = list2;
                            size = i5;
                            j2 = j2;
                            jB = j3;
                        }
                        i = i3;
                        C9489zJ1 c9489zJ2 = new C9489zJ1(c9489zJ1.a, c9489zJ1.b, this.e.h1(interfaceC7876tI0, j2), c9489zJ1.d, c9489zJ1.e, c9489zJ1.f, this.e.h1(interfaceC7876tI0, j), c9489zJ1.h, c9489zJ1.i, arrayList, c9489zJ1.j, c9489zJ1.l);
                        c9489zJ2.m = c9489zJ1.m;
                        c9252yR1.c(jB, c9489zJ2);
                    } else {
                        i = i3;
                    }
                } else {
                    i = i3;
                }
            } else {
                i = i3;
            }
            i3 = i + 1;
            iE = iE;
            zA = zA;
        }
        boolean z5 = zA;
        if (c9252yR1.e() == 0) {
            c0355Dk0.a = 0;
            this.a.h();
            return true;
        }
        for (int i6 = c0355Dk0.a - 1; -1 < i6; i6--) {
            long j5 = c0355Dk0.b[i6];
            if (c9252yR0.O) {
                int i7 = c9252yR0.R;
                long[] jArr = c9252yR0.P;
                Object[] objArr = c9252yR0.Q;
                int i8 = 0;
                for (int i9 = 0; i9 < i7; i9++) {
                    Object obj2 = objArr[i9];
                    if (obj2 != Y43.a) {
                        if (i9 != i8) {
                            jArr[i8] = jArr[i9];
                            objArr[i8] = obj2;
                            objArr[i9] = null;
                        }
                        i8++;
                    }
                }
                c9252yR0.O = false;
                c9252yR0.R = i8;
            }
            if (AbstractC6190n03.p(c9252yR0.P, c9252yR0.R, j5) < 0) {
                c0355Dk0.d(i6);
            }
        }
        ArrayList arrayList2 = new ArrayList(c9252yR1.e());
        int iE2 = c9252yR1.e();
        for (int i10 = 0; i10 < iE2; i10++) {
            arrayList2.add(c9252yR1.f(i10));
        }
        C7613sJ1 c7613sJ2 = new C7613sJ1(arrayList2, c7416rb);
        int size2 = arrayList2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i11);
            if (c7416rb.g(((C9489zJ1) obj).a)) {
                break;
            }
            i11++;
        }
        C9489zJ1 c9489zJ3 = (C9489zJ1) obj;
        if (c9489zJ3 != null) {
            boolean z6 = c9489zJ3.d;
            if (z) {
                z2 = false;
                if (!this.h && (z6 || c9489zJ3.h)) {
                    boolean zJ = AbstractC7158qc3.j(c9489zJ3, this.e.Q);
                    z3 = true;
                    this.h = !zJ;
                }
                if (this.h == this.g && (AbstractC7693sc3.d(c7613sJ2.d, 3) || AbstractC7693sc3.d(c7613sJ2.d, 4) || AbstractC7693sc3.d(c7613sJ2.d, 5))) {
                    c7613sJ2.d = this.h ? 4 : 5;
                } else if (!AbstractC7693sc3.d(c7613sJ2.d, 4) && this.g && !this.i) {
                    c7613sJ2.d = 3;
                } else if (AbstractC7693sc3.d(c7613sJ2.d, 5) && this.h && z6) {
                    c7613sJ2.d = 3;
                }
            } else {
                z2 = false;
                this.h = false;
            }
            z3 = true;
            if (this.h == this.g) {
                if (!AbstractC7693sc3.d(c7613sJ2.d, 4)) {
                    if (AbstractC7693sc3.d(c7613sJ2.d, 5)) {
                        c7613sJ2.d = 3;
                    }
                } else if (AbstractC7693sc3.d(c7613sJ2.d, 5)) {
                    c7613sJ2.d = 3;
                }
            } else if (!AbstractC7693sc3.d(c7613sJ2.d, 4)) {
                if (AbstractC7693sc3.d(c7613sJ2.d, 5)) {
                    c7613sJ2.d = 3;
                }
            } else if (AbstractC7693sc3.d(c7613sJ2.d, 5)) {
                c7613sJ2.d = 3;
            }
        } else {
            z2 = false;
            z3 = true;
        }
        if (!z5 && AbstractC7693sc3.d(c7613sJ2.d, 3) && (c7613sJ1 = this.f) != null) {
            ?? r1 = c7613sJ1.a;
            int size3 = r1.size();
            ?? r5 = c7613sJ2.a;
            if (size3 != r5.size()) {
                z4 = z3;
                break;
            }
            int size4 = r5.size();
            ?? r7 = z2;
            while (true) {
                if (r7 >= size4) {
                    z4 = z2;
                    break;
                }
                if (!C1935Sp1.c(((C9489zJ1) r1.get(r7)).c, ((C9489zJ1) r5.get(r7)).c)) {
                    z4 = z3;
                    break;
                }
                r7++;
            }
        } else {
            z4 = z3;
            break;
        }
        this.f = c7613sJ2;
        return z4;
    }

    @Override // defpackage.C0282Cs
    public final void c(C7416rb c7416rb) {
        super.c(c7416rb);
        C7613sJ1 c7613sJ1 = this.f;
        if (c7613sJ1 == null) {
            return;
        }
        this.g = this.h;
        List list = c7613sJ1.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C9489zJ1 c9489zJ1 = (C9489zJ1) list.get(i);
            boolean z = !c9489zJ1.d;
            long j = c9489zJ1.a;
            boolean z2 = !c7416rb.g(j);
            boolean z3 = !this.h;
            if ((z && z2) || (z && z3)) {
                C0355Dk0 c0355Dk0 = this.c;
                int i2 = c0355Dk0.a;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (j == c0355Dk0.b[i3]) {
                        c0355Dk0.d(i3);
                        break;
                    }
                }
            }
        }
        this.h = false;
        this.i = AbstractC7693sc3.d(c7613sJ1.d, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ai1] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [ai1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void f() {
        C8266uk1 c8266uk1 = this.a;
        int i = c8266uk1.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1.O;
            int i2 = 0;
            do {
                ((C9350yn1) objArr[i2]).f();
                i2++;
            } while (i2 < i);
        }
        ?? B = this.b;
        ?? c8266uk2 = 0;
        while (B != 0) {
            if (B instanceof CJ1) {
                ((CJ1) B).m0();
            } else if ((B.Q & 16) != 0 && (B instanceof AbstractC5260jY)) {
                AbstractC2902ai1 abstractC2902ai1 = ((AbstractC5260jY) B).c0;
                int i3 = 0;
                B = B;
                c8266uk2 = c8266uk2;
                while (abstractC2902ai1 != null) {
                    if ((abstractC2902ai1.Q & 16) != 0) {
                        i3++;
                        c8266uk2 = c8266uk2;
                        if (i3 == 1) {
                            B = abstractC2902ai1;
                        } else {
                            if (c8266uk2 == 0) {
                                c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                            }
                            if (B != 0) {
                                c8266uk2.c(B);
                                B = 0;
                            }
                            c8266uk2.c(abstractC2902ai1);
                        }
                    }
                    abstractC2902ai1 = abstractC2902ai1.T;
                    B = B;
                    c8266uk2 = c8266uk2;
                }
                if (i3 == 1) {
                }
            }
            B = S03.b(c8266uk2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [ai1] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean g(C7416rb c7416rb) {
        C8266uk1 c8266uk1;
        int i;
        C9252yR0 c9252yR0 = this.d;
        boolean z = true;
        if (c9252yR0.e() == 0) {
            z = false;
        } else {
            AbstractC2902ai1 abstractC2902ai1 = this.b;
            if (abstractC2902ai1.a0) {
                C7613sJ1 c7613sJ1 = this.f;
                long j = this.e.Q;
                ?? B = abstractC2902ai1;
                ?? c8266uk2 = 0;
                while (B != 0) {
                    if (B instanceof CJ1) {
                        ((CJ1) B).L(c7613sJ1, EnumC7881tJ1.Q, j);
                    } else if ((B.Q & 16) != 0 && (B instanceof AbstractC5260jY)) {
                        AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) B).c0;
                        int i2 = 0;
                        B = B;
                        c8266uk2 = c8266uk2;
                        while (abstractC2902ai2 != null) {
                            if ((abstractC2902ai2.Q & 16) != 0) {
                                i2++;
                                c8266uk2 = c8266uk2;
                                if (i2 == 1) {
                                    B = abstractC2902ai2;
                                } else {
                                    if (c8266uk2 == 0) {
                                        c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                    }
                                    if (B != 0) {
                                        c8266uk2.c(B);
                                        B = 0;
                                    }
                                    c8266uk2.c(abstractC2902ai2);
                                }
                            }
                            abstractC2902ai2 = abstractC2902ai2.T;
                            B = B;
                            c8266uk2 = c8266uk2;
                        }
                        if (i2 == 1) {
                        }
                    }
                    B = S03.b(c8266uk2);
                }
                if (abstractC2902ai1.a0 && (i = (c8266uk1 = this.a).Q) > 0) {
                    Object[] objArr = c8266uk1.O;
                    int i3 = 0;
                    do {
                        ((C9350yn1) objArr[i3]).g(c7416rb);
                        i3++;
                    } while (i3 < i);
                }
            } else {
                z = false;
            }
        }
        c(c7416rb);
        int i4 = c9252yR0.R;
        Object[] objArr2 = c9252yR0.Q;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr2[i5] = null;
        }
        c9252yR0.R = 0;
        c9252yR0.O = false;
        this.e = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [ai1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [ai1] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [ai1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [uk1] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [uk1] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(C7416rb c7416rb, boolean z) {
        C8266uk1 c8266uk1;
        int i;
        if (this.d.e() == 0) {
            return false;
        }
        ?? B = this.b;
        if (!B.a0) {
            return false;
        }
        C7613sJ1 c7613sJ1 = this.f;
        long j = this.e.Q;
        ?? B2 = B;
        ?? c8266uk2 = 0;
        while (B2 != 0) {
            if (B2 instanceof CJ1) {
                ((CJ1) B2).L(c7613sJ1, EnumC7881tJ1.O, j);
            } else if ((B2.Q & 16) != 0 && (B2 instanceof AbstractC5260jY)) {
                AbstractC2902ai1 abstractC2902ai1 = ((AbstractC5260jY) B2).c0;
                int i2 = 0;
                B2 = B2;
                c8266uk2 = c8266uk2;
                while (abstractC2902ai1 != null) {
                    if ((abstractC2902ai1.Q & 16) != 0) {
                        i2++;
                        c8266uk2 = c8266uk2;
                        if (i2 == 1) {
                            B2 = abstractC2902ai1;
                        } else {
                            if (c8266uk2 == 0) {
                                c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                            }
                            if (B2 != 0) {
                                c8266uk2.c(B2);
                                B2 = 0;
                            }
                            c8266uk2.c(abstractC2902ai1);
                        }
                    }
                    abstractC2902ai1 = abstractC2902ai1.T;
                    B2 = B2;
                    c8266uk2 = c8266uk2;
                }
                if (i2 == 1) {
                }
            }
            B2 = S03.b(c8266uk2);
        }
        if (B.a0 && (i = (c8266uk1 = this.a).Q) > 0) {
            Object[] objArr = c8266uk1.O;
            int i3 = 0;
            do {
                ((C9350yn1) objArr[i3]).h(c7416rb, z);
                i3++;
            } while (i3 < i);
        }
        if (B.a0) {
            ?? c8266uk3 = 0;
            while (B != 0) {
                if (B instanceof CJ1) {
                    ((CJ1) B).L(c7613sJ1, EnumC7881tJ1.P, j);
                } else if ((B.Q & 16) != 0 && (B instanceof AbstractC5260jY)) {
                    AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) B).c0;
                    int i4 = 0;
                    B = B;
                    c8266uk3 = c8266uk3;
                    while (abstractC2902ai2 != null) {
                        if ((abstractC2902ai2.Q & 16) != 0) {
                            i4++;
                            c8266uk3 = c8266uk3;
                            if (i4 == 1) {
                                B = abstractC2902ai2;
                            } else {
                                if (c8266uk3 == 0) {
                                    c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                }
                                if (B != 0) {
                                    c8266uk3.c(B);
                                    B = 0;
                                }
                                c8266uk3.c(abstractC2902ai2);
                            }
                        }
                        abstractC2902ai2 = abstractC2902ai2.T;
                        B = B;
                        c8266uk3 = c8266uk3;
                    }
                    if (i4 == 1) {
                    }
                }
                B = S03.b(c8266uk3);
            }
        }
        return true;
    }

    public final void i(long j, C2535Yj1 c2535Yj1) {
        C0355Dk0 c0355Dk0 = this.c;
        int i = 0;
        if (c0355Dk0.b(j) && c2535Yj1.b(this) < 0) {
            int i2 = c0355Dk0.a;
            for (int i3 = 0; i3 < i2; i3++) {
                if (j == c0355Dk0.b[i3]) {
                    c0355Dk0.d(i3);
                    break;
                }
            }
            this.d.d(j);
        }
        C8266uk1 c8266uk1 = this.a;
        int i4 = c8266uk1.Q;
        if (i4 > 0) {
            Object[] objArr = c8266uk1.O;
            do {
                ((C9350yn1) objArr[i]).i(j, c2535Yj1);
                i++;
            } while (i < i4);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.b + ", children=" + this.a + ", pointerIds=" + this.c + ')';
    }
}
