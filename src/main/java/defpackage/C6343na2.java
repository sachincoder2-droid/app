package defpackage;

import androidx.compose.material3.internal.a;

/* JADX INFO: renamed from: na2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6343na2 {
    public final boolean a;
    public final boolean b;
    public final C9274yW2 c;

    public C6343na2(boolean z, GY gy, EnumC6611oa2 enumC6611oa2, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z2) {
        this.a = z;
        this.b = z2;
        if (z && enumC6611oa2 == EnumC6611oa2.Q) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.".toString());
        }
        if (z2 && enumC6611oa2 == EnumC6611oa2.O) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.".toString());
        }
        this.c = new C9274yW2(enumC6611oa2, new C8006tm1(gy, 27), new C4956iO1(gy, 12), AbstractC6075ma2.b, interfaceC0139Bi0);
    }

    public static Object a(C6343na2 c6343na2, EnumC6611oa2 enumC6611oa2, InterfaceC4174fU interfaceC4174fU) {
        Object objB = a.b(c6343na2.c, enumC6611oa2, ((C8054ty1) c6343na2.c.k).h(), interfaceC4174fU);
        return objB == XU.O ? objB : UG2.a;
    }

    public final Object b(InterfaceC4174fU interfaceC4174fU) {
        if (!(!this.b)) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.".toString());
        }
        Object objA = a(this, EnumC6611oa2.O, interfaceC4174fU);
        return objA == XU.O ? objA : UG2.a;
    }

    public final boolean c() {
        return ((C9126xy1) this.c.g).getValue() != EnumC6611oa2.O;
    }

    public final Object d(InterfaceC4174fU interfaceC4174fU) {
        if (!(!this.a)) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.".toString());
        }
        Object objA = a(this, EnumC6611oa2.Q, interfaceC4174fU);
        return objA == XU.O ? objA : UG2.a;
    }
}
