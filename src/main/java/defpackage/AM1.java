package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class AM1 {
    public static final AM1 c = new AM1();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final C6666om0 a = new C6666om0(2);

    public final GZ1 a(Class cls) {
        GZ1 gz1S;
        C1064Kf1 c1064Kf1;
        Class cls2;
        AbstractC7049qC0.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        GZ1 gz1 = (GZ1) concurrentHashMap.get(cls);
        if (gz1 != null) {
            return gz1;
        }
        C6666om0 c6666om0 = this.a;
        c6666om0.getClass();
        Class cls3 = JZ1.a;
        if (!AbstractC0979Jk0.class.isAssignableFrom(cls) && (cls2 = JZ1.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        TN1 tn1MessageInfoFor = ((InterfaceC0752Hf1) c6666om0.P).messageInfoFor(cls);
        if ((tn1MessageInfoFor.d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC0979Jk0.class.isAssignableFrom(cls);
            AbstractC4580h0 abstractC4580h0 = tn1MessageInfoFor.a;
            if (zIsAssignableFrom) {
                c1064Kf1 = new C1064Kf1(JZ1.d, T80.a, abstractC4580h0);
            } else {
                WG2 wg2 = JZ1.b;
                S80 s80 = T80.b;
                if (s80 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                c1064Kf1 = new C1064Kf1(wg2, s80, abstractC4580h0);
            }
            gz1S = c1064Kf1;
        } else if (AbstractC0979Jk0.class.isAssignableFrom(cls)) {
            gz1S = tn1MessageInfoFor.d() == 1 ? C0960Jf1.s(tn1MessageInfoFor, AbstractC7207qn1.b, AbstractC4151fO0.b, JZ1.d, T80.a, NU0.b) : C0960Jf1.s(tn1MessageInfoFor, AbstractC7207qn1.b, AbstractC4151fO0.b, JZ1.d, null, NU0.b);
        } else if (tn1MessageInfoFor.d() == 1) {
            C6939pn1 c6939pn1 = AbstractC7207qn1.a;
            C3616dO0 c3616dO0 = AbstractC4151fO0.a;
            WG2 wg3 = JZ1.b;
            S80 s81 = T80.b;
            if (s81 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            gz1S = C0960Jf1.s(tn1MessageInfoFor, c6939pn1, c3616dO0, wg3, s81, NU0.a);
        } else {
            gz1S = C0960Jf1.s(tn1MessageInfoFor, AbstractC7207qn1.a, AbstractC4151fO0.a, JZ1.c, null, NU0.a);
        }
        GZ1 gz2 = (GZ1) concurrentHashMap.putIfAbsent(cls, gz1S);
        return gz2 != null ? gz2 : gz1S;
    }
}
