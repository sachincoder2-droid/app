package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: eY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3924eY1 extends HH0 implements InterfaceC0555Fi0 {
    public static final C3924eY1 Q = new C3924eY1(2, 0);
    public static final C3924eY1 R = new C3924eY1(2, 1);
    public static final C3924eY1 S = new C3924eY1(2, 2);
    public static final C3924eY1 T = new C3924eY1(2, 3);
    public static final C3924eY1 U = new C3924eY1(2, 4);
    public static final C3924eY1 V = new C3924eY1(2, 5);
    public static final C3924eY1 W = new C3924eY1(2, 6);
    public static final C3924eY1 X = new C3924eY1(2, 7);
    public static final C3924eY1 Y = new C3924eY1(2, 8);
    public static final C3924eY1 Z = new C3924eY1(2, 9);
    public static final C3924eY1 a0 = new C3924eY1(2, 10);
    public static final C3924eY1 b0 = new C3924eY1(2, 11);
    public static final C3924eY1 c0 = new C3924eY1(2, 12);
    public static final C3924eY1 d0 = new C3924eY1(2, 13);
    public static final C3924eY1 e0 = new C3924eY1(2, 14);
    public static final C3924eY1 f0 = new C3924eY1(2, 15);
    public static final C3924eY1 g0 = new C3924eY1(2, 16);
    public static final C3924eY1 h0 = new C3924eY1(2, 17);
    public static final C3924eY1 i0 = new C3924eY1(2, 18);
    public static final C3924eY1 j0 = new C3924eY1(2, 19);
    public static final C3924eY1 k0 = new C3924eY1(2, 20);
    public static final C3924eY1 l0 = new C3924eY1(2, 21);
    public static final C3924eY1 m0 = new C3924eY1(2, 22);
    public static final C3924eY1 n0 = new C3924eY1(2, 23);
    public static final C3924eY1 o0 = new C3924eY1(2, 24);
    public static final C3924eY1 p0 = new C3924eY1(2, 25);
    public static final C3924eY1 q0 = new C3924eY1(2, 26);
    public static final C3924eY1 r0 = new C3924eY1(2, 27);
    public static final C3924eY1 s0 = new C3924eY1(2, 28);
    public static final C3924eY1 t0 = new C3924eY1(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3924eY1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String str;
        InterfaceC0347Di0 interfaceC0347Di0;
        switch (this.P) {
            case 0:
                GX1 gx1 = (GX1) obj;
                C7518ry1 c7518ry1 = (C7518ry1) obj2;
                C9131xz2 c9131xz2 = new C9131xz2(c7518ry1.a);
                YJ1 yj1 = AbstractC4192fY1.a;
                C0833Hz2 c0833Hz2 = new C0833Hz2(c7518ry1.b);
                Object objA = AbstractC4192fY1.a(new C3298cB2(c7518ry1.c), AbstractC4192fY1.q, gx1);
                C8114uA2 c8114uA2 = C8114uA2.c;
                return AbstractC6820pM.a(c9131xz2, c0833Hz2, objA, AbstractC4192fY1.a(c7518ry1.d, AbstractC4192fY1.l, gx1));
            case 1:
                GX1 gx2 = (GX1) obj;
                B92 b92 = (B92) obj2;
                return AbstractC6820pM.a(AbstractC4192fY1.a(new C8427vM(b92.a), AbstractC4192fY1.p, gx2), AbstractC4192fY1.a(new C1935Sp1(b92.b), AbstractC4192fY1.r, gx2), Float.valueOf(b92.c));
            case 2:
                GX1 gx3 = (GX1) obj;
                C7192qj2 c7192qj2 = (C7192qj2) obj2;
                C8427vM c8427vM = new C8427vM(c7192qj2.a.a());
                C3657dY1 c3657dY1 = AbstractC4192fY1.p;
                Object objA2 = AbstractC4192fY1.a(c8427vM, c3657dY1, gx3);
                C3298cB2 c3298cB2 = new C3298cB2(c7192qj2.b);
                C3657dY1 c3657dY2 = AbstractC4192fY1.q;
                Object objA3 = AbstractC4192fY1.a(c3298cB2, c3657dY2, gx3);
                C1794Rg0 c1794Rg0 = C1794Rg0.P;
                Object objA4 = AbstractC4192fY1.a(c7192qj2.c, AbstractC4192fY1.m, gx3);
                Object objA5 = AbstractC4192fY1.a(new C3298cB2(c7192qj2.h), c3657dY2, gx3);
                Object objA6 = AbstractC4192fY1.a(c7192qj2.i, AbstractC4192fY1.n, gx3);
                Object objA7 = AbstractC4192fY1.a(c7192qj2.j, AbstractC4192fY1.k, gx3);
                C9516zQ0 c9516zQ0 = C9516zQ0.Q;
                Object objA8 = AbstractC4192fY1.a(c7192qj2.k, AbstractC4192fY1.s, gx3);
                Object objA9 = AbstractC4192fY1.a(new C8427vM(c7192qj2.l), c3657dY1, gx3);
                Object objA10 = AbstractC4192fY1.a(c7192qj2.m, AbstractC4192fY1.j, gx3);
                B92 b93 = B92.d;
                return AbstractC6820pM.a(objA2, objA3, objA4, c7192qj2.d, c7192qj2.e, -1, c7192qj2.g, objA5, objA6, objA7, objA8, objA9, objA10, AbstractC4192fY1.a(c7192qj2.n, AbstractC4192fY1.o, gx3));
            case 3:
                return Integer.valueOf(((C0521Ez2) obj2).a);
            case 4:
                C7846tA2 c7846tA2 = (C7846tA2) obj2;
                return AbstractC6820pM.a(Float.valueOf(c7846tA2.a), Float.valueOf(c7846tA2.b));
            case 5:
                GX1 gx4 = (GX1) obj;
                C8114uA2 c8114uA3 = (C8114uA2) obj2;
                C3298cB2 c3298cB3 = new C3298cB2(c8114uA3.a);
                C3657dY1 c3657dY3 = AbstractC4192fY1.q;
                return AbstractC6820pM.a(AbstractC4192fY1.a(c3298cB3, c3657dY3, gx4), AbstractC4192fY1.a(new C3298cB2(c8114uA3.b), c3657dY3, gx4));
            case 6:
                GX1 gx5 = (GX1) obj;
                MA2 ma2 = (MA2) obj2;
                C7192qj2 c7192qj3 = ma2.a;
                YJ1 yj2 = AbstractC4192fY1.h;
                return AbstractC6820pM.a(AbstractC4192fY1.a(c7192qj3, yj2, gx5), AbstractC4192fY1.a(ma2.b, yj2, gx5), AbstractC4192fY1.a(ma2.c, yj2, gx5), AbstractC4192fY1.a(ma2.d, yj2, gx5));
            case 7:
                long j = ((SA2) obj2).a;
                int i = SA2.c;
                Integer numValueOf = Integer.valueOf((int) (j >> 32));
                YJ1 yj3 = AbstractC4192fY1.a;
                return AbstractC6820pM.a(numValueOf, Integer.valueOf((int) (j & 4294967295L)));
            case 8:
                long j2 = ((C3298cB2) obj2).a;
                if (C3298cB2.a(j2, C3298cB2.c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(C3298cB2.c(j2));
                YJ1 yj4 = AbstractC4192fY1.a;
                return AbstractC6820pM.a(fValueOf, new C3566dB2(C3298cB2.b(j2)));
            case 9:
                String str2 = ((LI2) obj2).a;
                YJ1 yj5 = AbstractC4192fY1.a;
                return str2;
            case 10:
                String str3 = ((C6815pK2) obj2).a;
                YJ1 yj6 = AbstractC4192fY1.a;
                return str3;
            case 11:
                return Integer.valueOf(((X02) obj2).g());
            case 12:
                return Long.valueOf(((C9151y32) obj2).d.get());
            case TYPE_UINT32_VALUE:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                return arrayList;
            case TYPE_ENUM_VALUE:
                return (UG2) obj;
            case TYPE_SFIXED32_VALUE:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 16:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case TYPE_SINT32_VALUE:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case TYPE_SINT64_VALUE:
                C6058mW1 c6058mW1 = (C6058mW1) obj;
                int i2 = ((C6058mW1) obj2).a;
                return c6058mW1;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return (String) obj;
            case 20:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayList2 = new ArrayList(list3);
                arrayList2.addAll(list4);
                return arrayList2;
            case 21:
                Float f = (Float) obj;
                ((Number) obj2).floatValue();
                return f;
            case 22:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 23:
                I0 i1 = (I0) obj;
                I0 i3 = (I0) obj2;
                if (i1 == null || (str = i1.a) == null) {
                    str = i3.a;
                }
                if (i1 == null || (interfaceC0347Di0 = i1.b) == null) {
                    interfaceC0347Di0 = i3.b;
                }
                return new I0(str, interfaceC0347Di0);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return obj == null ? obj2 : obj;
            case 25:
                return (EnumC6611oa2) ((C9126xy1) ((C6343na2) obj2).c.g).getValue();
            case 26:
                C4365gA2 c4365gA2 = (C4365gA2) obj2;
                return AbstractC6820pM.i(Float.valueOf(c4365gA2.a.h()), Boolean.valueOf(((EnumC1855Rv1) c4365gA2.e.getValue()) == EnumC1855Rv1.O));
            case 27:
                NU nu = (NU) obj2;
                if (!(nu instanceof InterfaceC6243nB2)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? nu : Integer.valueOf(iIntValue + 1);
            case 28:
                InterfaceC6243nB2 interfaceC6243nB2 = (InterfaceC6243nB2) obj;
                NU nu2 = (NU) obj2;
                if (interfaceC6243nB2 != null) {
                    return interfaceC6243nB2;
                }
                return nu2 instanceof InterfaceC6243nB2 ? (InterfaceC6243nB2) nu2 : null;
            default:
                return (C7314rB2) obj;
        }
    }
}
