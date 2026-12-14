package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class SK2 extends HH0 implements InterfaceC0035Ai0 {
    public static final SK2 Q = new SK2(0, 0);
    public static final SK2 R = new SK2(0, 1);
    public static final SK2 S = new SK2(0, 2);
    public static final SK2 T = new SK2(0, 3);
    public static final SK2 U = new SK2(0, 4);
    public static final SK2 V = new SK2(0, 5);
    public static final SK2 W = new SK2(0, 6);
    public static final SK2 X = new SK2(0, 7);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SK2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        int i = 0;
        switch (this.P) {
            case 0:
            case 1:
                return ug2;
            case 2:
                return "-";
            case 3:
                byte[] bArr = new byte[10080];
                ZP2.a(bArr, 0, 2160, 660.0d);
                ZP2.a(bArr, 2160, 2880, 990.0d);
                return bArr;
            case 4:
                C4005eq1 c4005eq1A = C4516gk0.b.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1A.b(15L, timeUnit);
                c4005eq1A.e(20L, timeUnit);
                c4005eq1A.a(35L, timeUnit);
                c4005eq1A.h = true;
                c4005eq1A.i = true;
                List list = AbstractC7226qs0.a;
                c4005eq1A.d.add(new C5083is0(i));
                return new C4273fq1(c4005eq1A);
            case 5:
                C4005eq1 c4005eq1A2 = FS2.a().a();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c4005eq1A2.e(60L, timeUnit2);
                c4005eq1A2.a(70L, timeUnit2);
                return new C4273fq1(c4005eq1A2);
            case 6:
                return new C3951ee0();
            case 7:
                LinkedHashSet<String> linkedHashSetG = B52.g(WW2.b, WW2.c);
                ArrayList arrayList = new ArrayList();
                for (String str : linkedHashSetG) {
                    LQ1 lq1 = C7043qA2.a;
                    AbstractC8159uM.u(AbstractC6820pM.i(str, C7043qA2.b(str), C7043qA2.e(str)), arrayList);
                }
                return AbstractC6552oM.t0(arrayList);
            case 8:
                return ug2;
            case 9:
                return Float.valueOf(0.0f);
            default:
                return Boolean.valueOf(C3618dO2.e(90000L, System.currentTimeMillis()) != null);
        }
    }
}
