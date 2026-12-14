package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.location.LocationManager;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Pa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1562Pa0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1562Pa0(int i, Object obj, Object obj2) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    private final Object c(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        VV0 vv0 = (VV0) this.Q;
        synchronized (vv0) {
            try {
                vv0.e();
                List list = (List) vv0.g.getValue();
                C2544Yl2 c2544Yl2 = vv0.g;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((ZK1) obj2).a != jLongValue) {
                        arrayList.add(obj2);
                    }
                }
                c2544Yl2.getClass();
                c2544Yl2.j(null, arrayList);
                if (((List) vv0.g.getValue()).size() != list.size()) {
                    vv0.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        GD0 gd0 = MayaForegroundService.T5;
        Context context = (Context) this.R;
        MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
        if (mayaForegroundService != null) {
            mayaForegroundService.y3();
        } else {
            GD0.G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REARM_ALERTS"));
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:218:0x081e  */
    /* JADX WARN: Code duplicated, block: B:221:0x082f  */
    /* JADX WARN: Code duplicated, block: B:223:0x083e  */
    /* JADX WARN: Code duplicated, block: B:246:0x088d  */
    /* JADX WARN: Code duplicated, block: B:249:0x089e  */
    /* JADX WARN: Code duplicated, block: B:251:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:274:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:277:0x090f  */
    /* JADX WARN: Code duplicated, block: B:279:0x091e  */
    /* JADX WARN: Code duplicated, block: B:283:0x092a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0935  */
    /* JADX WARN: Code duplicated, block: B:289:0x0949  */
    /* JADX WARN: Code duplicated, block: B:291:0x0953  */
    /* JADX WARN: Code duplicated, block: B:292:0x0955  */
    /* JADX WARN: Code duplicated, block: B:294:0x095d  */
    /* JADX WARN: Code duplicated, block: B:296:0x0960  */
    /* JADX WARN: Code duplicated, block: B:298:0x0966  */
    /* JADX WARN: Code duplicated, block: B:299:0x0968  */
    /* JADX WARN: Code duplicated, block: B:301:0x0970  */
    /* JADX WARN: Code duplicated, block: B:306:0x0979  */
    /* JADX WARN: Code duplicated, block: B:309:0x098a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0999  */
    /* JADX WARN: Code duplicated, block: B:413:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:414:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:469:0x0841 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x08b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:0x0921 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x0974 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x099c A[SYNTHETIC] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C5911ly1 c5911ly1;
        Object c5459kG2;
        Object objB;
        C2425Xi c2425Xi;
        Object nu1;
        ArrayList arrayList;
        int size;
        int i;
        C1794Rg0 c1794Rg0;
        int size2;
        int i2;
        C1794Rg0 c1794Rg1;
        C1794Rg0 c1794Rg2;
        int size3;
        int i3;
        Object obj2;
        C1794Rg0 c1794Rg3;
        int iC;
        int i4;
        Object obj3;
        int size4;
        int i5;
        Object obj4;
        int size5;
        int i6;
        Object obj5;
        Typeface typefaceF;
        List<C5911ly1> listSingletonList;
        String str;
        AbstractC2439Xl1 abstractC2439Xl1;
        AbstractC2439Xl1 abstractC2439Xl1F;
        C6825pN0 c6825pN0F;
        int i7 = 4;
        C5727lG2 c5727lG2 = null;
        int i8 = 3;
        z = false;
        boolean z = false;
        switch (this.P) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C3970ei c3970ei = (C3970ei) this.Q;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                interfaceC6123mk1.setValue(zBooleanValue ? B52.h((Set) interfaceC6123mk1.getValue(), c3970ei.a) : B52.d((Set) interfaceC6123mk1.getValue(), c3970ei.a));
                return UG2.a;
            case 1:
                String str2 = ((C5013ic0) obj).c;
                ((C6887pc0) this.Q).getClass();
                return Boolean.valueOf(C6887pc0.e(str2, (String) this.R));
            case 2:
                ((C1703Qj1) this.Q).b((InterfaceC5173jC0) this.R);
                return UG2.a;
            case 3:
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj;
                C7710sg0 c7710sg0 = (C7710sg0) this.Q;
                C9318yg0 c9318yg0 = c7710sg0.d;
                C5191jG2 c5191jG2 = (C5191jG2) this.R;
                C5273jb c5273jb = c7710sg0.a;
                I i9 = c7710sg0.f;
                c9318yg0.getClass();
                AbstractC7442rg0 abstractC7442rg0 = c5191jG2.a;
                if (abstractC7442rg0 instanceof C8514vg0) {
                    List list = ((C8514vg0) abstractC7442rg0).T;
                    C1794Rg0 c1794Rg4 = c5191jG2.b;
                    int i10 = c5191jG2.c;
                    ArrayList arrayList2 = new ArrayList(list.size());
                    int size6 = list.size();
                    for (int i11 = 0; i11 < size6; i11++) {
                        Object obj6 = list.get(i11);
                        C6586oU1 c6586oU1 = (C6586oU1) obj6;
                        if (AbstractC2894ag3.b(c6586oU1.b, c1794Rg4) && C1378Ng0.a(c6586oU1.c, i10)) {
                            arrayList2.add(obj6);
                        }
                    }
                    if (!(!arrayList2.isEmpty())) {
                        ArrayList arrayList3 = new ArrayList(list.size());
                        int size7 = list.size();
                        for (int i12 = 0; i12 < size7; i12++) {
                            Object obj7 = list.get(i12);
                            if (C1378Ng0.a(((C6586oU1) obj7).c, i10)) {
                                arrayList3.add(obj7);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            list = arrayList3;
                        }
                        int iCompareTo = c1794Rg4.compareTo(C1794Rg0.P);
                        int i13 = c1794Rg4.O;
                        if (iCompareTo < 0) {
                            int size8 = list.size();
                            C1794Rg0 c1794Rg5 = null;
                            C1794Rg0 c1794Rg6 = null;
                            for (int i14 = 0; i14 < size8; i14++) {
                                C1794Rg0 c1794Rg7 = ((C6586oU1) list.get(i14)).b;
                                int iC2 = AbstractC2894ag3.c(c1794Rg7.O, i13);
                                int i15 = c1794Rg7.O;
                                if (iC2 < 0) {
                                    if (c1794Rg5 == null || AbstractC2894ag3.c(i15, c1794Rg5.O) > 0) {
                                        c1794Rg5 = c1794Rg7;
                                    }
                                } else if (AbstractC2894ag3.c(i15, i13) <= 0) {
                                    c1794Rg5 = c1794Rg7;
                                    c1794Rg6 = c1794Rg5;
                                    if (c1794Rg5 == null) {
                                        c1794Rg5 = c1794Rg6;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    size5 = list.size();
                                    for (i6 = 0; i6 < size5; i6++) {
                                        obj5 = list.get(i6);
                                        if (AbstractC2894ag3.b(((C6586oU1) obj5).b, c1794Rg5)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                } else if (c1794Rg6 == null || AbstractC2894ag3.c(i15, c1794Rg6.O) < 0) {
                                    c1794Rg6 = c1794Rg7;
                                }
                            }
                            if (c1794Rg5 == null) {
                                c1794Rg5 = c1794Rg6;
                            }
                            arrayList = new ArrayList(list.size());
                            size5 = list.size();
                            while (i6 < size5) {
                                obj5 = list.get(i6);
                                if (AbstractC2894ag3.b(((C6586oU1) obj5).b, c1794Rg5)) {
                                    arrayList.add(obj5);
                                }
                            }
                        } else {
                            C1794Rg0 c1794Rg8 = C1794Rg0.Q;
                            if (c1794Rg4.compareTo(c1794Rg8) > 0) {
                                int size9 = list.size();
                                C1794Rg0 c1794Rg9 = null;
                                C1794Rg0 c1794Rg10 = null;
                                for (int i16 = 0; i16 < size9; i16++) {
                                    C1794Rg0 c1794Rg11 = ((C6586oU1) list.get(i16)).b;
                                    int iC3 = AbstractC2894ag3.c(c1794Rg11.O, i13);
                                    int i17 = c1794Rg11.O;
                                    if (iC3 < 0) {
                                        if (c1794Rg9 == null || AbstractC2894ag3.c(i17, c1794Rg9.O) > 0) {
                                            c1794Rg9 = c1794Rg11;
                                        }
                                    } else if (AbstractC2894ag3.c(i17, i13) <= 0) {
                                        c1794Rg9 = c1794Rg11;
                                        c1794Rg10 = c1794Rg9;
                                        if (c1794Rg10 != null) {
                                            c1794Rg9 = c1794Rg10;
                                        }
                                        arrayList = new ArrayList(list.size());
                                        size4 = list.size();
                                        for (i5 = 0; i5 < size4; i5++) {
                                            obj4 = list.get(i5);
                                            if (AbstractC2894ag3.b(((C6586oU1) obj4).b, c1794Rg9)) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                    } else if (c1794Rg10 == null || AbstractC2894ag3.c(i17, c1794Rg10.O) < 0) {
                                        c1794Rg10 = c1794Rg11;
                                    }
                                }
                                if (c1794Rg10 != null) {
                                    c1794Rg9 = c1794Rg10;
                                }
                                arrayList = new ArrayList(list.size());
                                size4 = list.size();
                                while (i5 < size4) {
                                    obj4 = list.get(i5);
                                    if (AbstractC2894ag3.b(((C6586oU1) obj4).b, c1794Rg9)) {
                                        arrayList.add(obj4);
                                    }
                                }
                            } else {
                                int size10 = list.size();
                                C1794Rg0 c1794Rg12 = null;
                                C1794Rg0 c1794Rg13 = null;
                                for (int i18 = 0; i18 < size10; i18++) {
                                    C1794Rg0 c1794Rg14 = ((C6586oU1) list.get(i18)).b;
                                    if (AbstractC2894ag3.c(c1794Rg14.O, c1794Rg8.O) <= 0) {
                                        int iC4 = AbstractC2894ag3.c(c1794Rg14.O, i13);
                                        int i19 = c1794Rg14.O;
                                        if (iC4 < 0) {
                                            if (c1794Rg12 == null || AbstractC2894ag3.c(i19, c1794Rg12.O) > 0) {
                                                c1794Rg12 = c1794Rg14;
                                            }
                                        } else if (AbstractC2894ag3.c(i19, i13) <= 0) {
                                            c1794Rg12 = c1794Rg14;
                                            c1794Rg13 = c1794Rg12;
                                            if (c1794Rg13 != null) {
                                                c1794Rg12 = c1794Rg13;
                                            }
                                            arrayList = new ArrayList(list.size());
                                            size = list.size();
                                            for (i = 0; i < size; i++) {
                                                obj3 = list.get(i);
                                                if (AbstractC2894ag3.b(((C6586oU1) obj3).b, c1794Rg12)) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            if (arrayList.isEmpty()) {
                                                c1794Rg0 = C1794Rg0.Q;
                                                size2 = list.size();
                                                c1794Rg1 = null;
                                                c1794Rg2 = null;
                                                for (i2 = 0; i2 < size2; i2++) {
                                                    c1794Rg3 = ((C6586oU1) list.get(i2)).b;
                                                    if (c1794Rg0 != null || AbstractC2894ag3.c(c1794Rg3.O, c1794Rg0.O) >= 0) {
                                                        iC = AbstractC2894ag3.c(c1794Rg3.O, i13);
                                                        i4 = c1794Rg3.O;
                                                        if (iC < 0) {
                                                            if (c1794Rg1 != null || AbstractC2894ag3.c(i4, c1794Rg1.O) > 0) {
                                                                c1794Rg1 = c1794Rg3;
                                                            }
                                                        } else if (AbstractC2894ag3.c(i4, i13) <= 0) {
                                                            c1794Rg1 = c1794Rg3;
                                                            c1794Rg2 = c1794Rg1;
                                                            if (c1794Rg2 != null) {
                                                                c1794Rg1 = c1794Rg2;
                                                            }
                                                            arrayList = new ArrayList(list.size());
                                                            size3 = list.size();
                                                            for (i3 = 0; i3 < size3; i3++) {
                                                                obj2 = list.get(i3);
                                                                if (AbstractC2894ag3.b(((C6586oU1) obj2).b, c1794Rg1)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                        } else if (c1794Rg2 != null || AbstractC2894ag3.c(i4, c1794Rg2.O) < 0) {
                                                            c1794Rg2 = c1794Rg3;
                                                        }
                                                    }
                                                }
                                                if (c1794Rg2 != null) {
                                                    c1794Rg1 = c1794Rg2;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i3 < size3) {
                                                    obj2 = list.get(i3);
                                                    if (AbstractC2894ag3.b(((C6586oU1) obj2).b, c1794Rg1)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            }
                                        } else if (c1794Rg13 == null || AbstractC2894ag3.c(i19, c1794Rg13.O) < 0) {
                                            c1794Rg13 = c1794Rg14;
                                        }
                                    }
                                }
                                if (c1794Rg13 != null) {
                                    c1794Rg12 = c1794Rg13;
                                }
                                arrayList = new ArrayList(list.size());
                                size = list.size();
                                while (i < size) {
                                    obj3 = list.get(i);
                                    if (AbstractC2894ag3.b(((C6586oU1) obj3).b, c1794Rg12)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    c1794Rg0 = C1794Rg0.Q;
                                    size2 = list.size();
                                    c1794Rg1 = null;
                                    c1794Rg2 = null;
                                    while (i2 < size2) {
                                        c1794Rg3 = ((C6586oU1) list.get(i2)).b;
                                        if (c1794Rg0 != null) {
                                            iC = AbstractC2894ag3.c(c1794Rg3.O, i13);
                                            i4 = c1794Rg3.O;
                                            if (iC < 0) {
                                                if (c1794Rg1 != null) {
                                                    c1794Rg1 = c1794Rg3;
                                                } else {
                                                    c1794Rg1 = c1794Rg3;
                                                }
                                            } else if (AbstractC2894ag3.c(i4, i13) <= 0) {
                                                c1794Rg1 = c1794Rg3;
                                                c1794Rg2 = c1794Rg1;
                                                if (c1794Rg2 != null) {
                                                    c1794Rg1 = c1794Rg2;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i3 < size3) {
                                                    obj2 = list.get(i3);
                                                    if (AbstractC2894ag3.b(((C6586oU1) obj2).b, c1794Rg1)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (c1794Rg2 != null) {
                                                c1794Rg2 = c1794Rg3;
                                            } else {
                                                c1794Rg2 = c1794Rg3;
                                            }
                                        } else {
                                            iC = AbstractC2894ag3.c(c1794Rg3.O, i13);
                                            i4 = c1794Rg3.O;
                                            if (iC < 0) {
                                                if (c1794Rg1 != null) {
                                                    c1794Rg1 = c1794Rg3;
                                                } else {
                                                    c1794Rg1 = c1794Rg3;
                                                }
                                            } else if (AbstractC2894ag3.c(i4, i13) <= 0) {
                                                c1794Rg1 = c1794Rg3;
                                                c1794Rg2 = c1794Rg1;
                                                if (c1794Rg2 != null) {
                                                    c1794Rg1 = c1794Rg2;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i3 < size3) {
                                                    obj2 = list.get(i3);
                                                    if (AbstractC2894ag3.b(((C6586oU1) obj2).b, c1794Rg1)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (c1794Rg2 != null) {
                                                c1794Rg2 = c1794Rg3;
                                            } else {
                                                c1794Rg2 = c1794Rg3;
                                            }
                                        }
                                    }
                                    if (c1794Rg2 != null) {
                                        c1794Rg1 = c1794Rg2;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    size3 = list.size();
                                    while (i3 < size3) {
                                        obj2 = list.get(i3);
                                        if (AbstractC2894ag3.b(((C6586oU1) obj2).b, c1794Rg1)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        arrayList2 = arrayList;
                    }
                    C7398rW2 c7398rW2 = c9318yg0.a;
                    int size11 = arrayList2.size();
                    int i20 = 0;
                    ArrayList arrayListK = null;
                    while (true) {
                        if (i20 < size11) {
                            C6586oU1 c6586oU2 = (C6586oU1) arrayList2.get(i20);
                            int i21 = c6586oU2.e;
                            if (AbstractC6235n93.b(i21, 0)) {
                                synchronized (((C8128uE0) c7398rW2.R)) {
                                    try {
                                        c5273jb.getClass();
                                        C2529Yi c2529Yi = new C2529Yi(c6586oU2);
                                        C2425Xi c2425Xi2 = (C2425Xi) ((C9369ys0) c7398rW2.P).b(c2529Yi);
                                        if (c2425Xi2 == null) {
                                            c2425Xi2 = (C2425Xi) ((C0525Fa2) c7398rW2.Q).a(c2529Yi);
                                        }
                                        if (c2425Xi2 != null) {
                                            objB = c2425Xi2.a;
                                        } else {
                                            try {
                                                objB = c5273jb.b(c6586oU2);
                                                C7398rW2.J(c7398rW2, c6586oU2, c5273jb, objB);
                                            } catch (Exception e) {
                                                throw new IllegalStateException("Unable to load font " + c6586oU2, e);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (objB == null) {
                                    throw new IllegalStateException("Unable to load font " + c6586oU2);
                                }
                                c5911ly1 = new C5911ly1(arrayListK, AbstractC9450z93.d(c5191jG2.d, objB, c6586oU2, c5191jG2.b, c5191jG2.c));
                            } else if (AbstractC6235n93.b(i21, 1)) {
                                synchronized (((C8128uE0) c7398rW2.R)) {
                                    try {
                                        c5273jb.getClass();
                                        C2529Yi c2529Yi2 = new C2529Yi(c6586oU2);
                                        C2425Xi c2425Xi3 = (C2425Xi) ((C9369ys0) c7398rW2.P).b(c2529Yi2);
                                        if (c2425Xi3 == null) {
                                            c2425Xi3 = (C2425Xi) ((C0525Fa2) c7398rW2.Q).a(c2529Yi2);
                                        }
                                        if (c2425Xi3 != null) {
                                            nu1 = c2425Xi3.a;
                                        } else {
                                            try {
                                                nu1 = c5273jb.b(c6586oU2);
                                            } catch (Throwable th2) {
                                                nu1 = new NU1(th2);
                                            }
                                            if (nu1 instanceof NU1) {
                                                nu1 = null;
                                            }
                                            C7398rW2.J(c7398rW2, c6586oU2, c5273jb, nu1);
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                    break;
                                }
                                if (nu1 != null) {
                                    c5911ly1 = new C5911ly1(arrayListK, AbstractC9450z93.d(c5191jG2.d, nu1, c6586oU2, c5191jG2.b, c5191jG2.c));
                                } else {
                                    i20++;
                                }
                            } else {
                                if (!AbstractC6235n93.b(i21, 2)) {
                                    throw new IllegalStateException("Unknown font type " + c6586oU2);
                                }
                                c7398rW2.getClass();
                                c5273jb.getClass();
                                C2529Yi c2529Yi3 = new C2529Yi(c6586oU2);
                                synchronized (((C8128uE0) c7398rW2.R)) {
                                    c2425Xi = (C2425Xi) ((C9369ys0) c7398rW2.P).b(c2529Yi3);
                                    if (c2425Xi == null) {
                                        c2425Xi = (C2425Xi) ((C0525Fa2) c7398rW2.Q).a(c2529Yi3);
                                    }
                                    break;
                                }
                                if (c2425Xi != null) {
                                    Object obj8 = c2425Xi.a;
                                    if (obj8 != null) {
                                        c5911ly1 = new C5911ly1(arrayListK, AbstractC9450z93.d(c5191jG2.d, obj8, c6586oU2, c5191jG2.b, c5191jG2.c));
                                    }
                                } else if (arrayListK == null) {
                                    arrayListK = AbstractC6820pM.k(c6586oU2);
                                } else {
                                    arrayListK.add(c6586oU2);
                                }
                                i20++;
                            }
                        } else {
                            c5911ly1 = new C5911ly1(arrayListK, i9.k(c5191jG2));
                        }
                    }
                    List list2 = (List) c5911ly1.O;
                    Object obj9 = c5911ly1.P;
                    if (list2 == null) {
                        c5459kG2 = new C5727lG2(obj9, true);
                        c5727lG2 = null;
                    } else {
                        C1801Ri c1801Ri = new C1801Ri(list2, obj9, c5191jG2, c9318yg0.a, interfaceC0139Bi0, c5273jb);
                        c5727lG2 = null;
                        AbstractC5030if3.f(c9318yg0.b, null, 4, new C8782wg0(c1801Ri, null), 1);
                        c5459kG2 = new C5459kG2(c1801Ri);
                    }
                } else {
                    c5459kG2 = null;
                }
                if (c5459kG2 != null) {
                    return c5459kG2;
                }
                C2659Zo1 c2659Zo1 = ((C7710sg0) this.Q).e;
                C5191jG2 c5191jG3 = (C5191jG2) this.R;
                c2659Zo1.getClass();
                AbstractC7442rg0 abstractC7442rg1 = c5191jG3.a;
                boolean z2 = abstractC7442rg1 == null ? true : abstractC7442rg1 instanceof C6328nX;
                InterfaceC9205yF1 interfaceC9205yF1 = (InterfaceC9205yF1) c2659Zo1.P;
                int i22 = c5191jG3.c;
                C1794Rg0 c1794Rg15 = c5191jG3.b;
                if (z2) {
                    typefaceF = interfaceC9205yF1.c(i22, c1794Rg15);
                } else {
                    if (!(abstractC7442rg1 instanceof C1290Mk0)) {
                        if (abstractC7442rg1 instanceof FP0) {
                            typefaceF = (Typeface) ((FP0) abstractC7442rg1).T.O;
                        }
                        if (c5727lG2 != null) {
                            return c5727lG2;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typefaceF = interfaceC9205yF1.f((C1290Mk0) abstractC7442rg1, c1794Rg15, i22);
                }
                c5727lG2 = new C5727lG2(typefaceF, true);
                if (c5727lG2 != null) {
                    return c5727lG2;
                }
                throw new IllegalStateException("Could not load font");
            case 4:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                ((InterfaceC6123mk1) this.R).setValue(bool);
                C5730lH1 c5730lH1 = (C5730lH1) this.Q;
                try {
                    c5730lH1.a.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("invites_on", zBooleanValue2).apply();
                    break;
                } catch (Throwable unused) {
                }
                c5730lH1.t(zBooleanValue2 ? "switch on" : "switch off");
                return UG2.a;
            case 5:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                AbstractC6885pb3.k(interfaceC2990b30, 1.0f, 1.0f, 76.0f, 76.0f, 8.0f, C0247Cj0.N);
                for (C5911ly1 c5911ly2 : AbstractC6820pM.i(new C5911ly1(Float.valueOf(1.0f), Float.valueOf(1.0f)), new C5911ly1(Float.valueOf(39.0f), Float.valueOf(1.0f)), new C5911ly1(Float.valueOf(20.0f), Float.valueOf(20.0f)), new C5911ly1(Float.valueOf(58.0f), Float.valueOf(20.0f)), new C5911ly1(Float.valueOf(1.0f), Float.valueOf(39.0f)), new C5911ly1(Float.valueOf(39.0f), Float.valueOf(39.0f)), new C5911ly1(Float.valueOf(20.0f), Float.valueOf(58.0f)), new C5911ly1(Float.valueOf(58.0f), Float.valueOf(58.0f)))) {
                    InterfaceC2990b30.e0(interfaceC2990b30, C0247Cj0.O, R73.a(((Number) c5911ly2.O).floatValue(), ((Number) c5911ly2.P).floatValue()), AbstractC4986iW.a(19.0f, 19.0f), 0.0f, null, 120);
                }
                long j = C0247Cj0.P;
                InterfaceC2990b30.Q(interfaceC2990b30, (InterfaceC0620Fy1) this.Q, j, null, 60);
                InterfaceC2990b30.Q(interfaceC2990b30, (InterfaceC0620Fy1) this.R, j, null, 60);
                AbstractC6885pb3.m(interfaceC2990b30, 42.0f, 36.0f, 1.8f, C0247Cj0.N);
                return UG2.a;
            case 6:
                ((C6946pp0) this.Q).P.removeCallbacks((Runnable) this.R);
                return UG2.a;
            case 7:
                BA0 ba0 = (BA0) this.Q;
                C8266uk1 c8266uk1 = ba0.a;
                C9184yA0 c9184yA0 = (C9184yA0) this.R;
                c8266uk1.c(c9184yA0);
                ba0.b.setValue(Boolean.TRUE);
                return new C0938Ja(i8, ba0, c9184yA0);
            case 8:
                C2881ae0 c2881ae0 = (C2881ae0) this.Q;
                Object obj10 = c2881ae0.b;
                InterfaceC2077Tz interfaceC2077Tz = (InterfaceC2077Tz) this.R;
                synchronized (obj10) {
                    ((List) c2881ae0.c).remove(interfaceC2077Tz);
                }
                return UG2.a;
            case 9:
                C9220yJ0 c9220yJ0C = ((C9488zJ0) this.Q).c(((Number) obj).intValue());
                List list3 = c9220yJ0C.a;
                ArrayList arrayList4 = new ArrayList(list3.size());
                int size12 = list3.size();
                int i23 = c9220yJ0C.b;
                int i24 = 0;
                for (int i25 = 0; i25 < size12; i25++) {
                    int i26 = (int) ((C2338Wm0) list3.get(i25)).a;
                    arrayList4.add(new C5911ly1(Integer.valueOf(i23), new C5772lS(((C6809pJ0) this.R).a(i24, i26))));
                    i23++;
                    i24 += i26;
                }
                return arrayList4;
            case 10:
                BK0 bk0 = (BK0) this.Q;
                LinkedHashSet linkedHashSet = bk0.c;
                Object obj11 = this.R;
                linkedHashSet.remove(obj11);
                return new C0938Ja(i7, bk0, obj11);
            case 11:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                ArrayList arrayListD = Cc3.d((List) this.Q, (InterfaceC0035Ai0) ((C2813aO0) this.R).b);
                if (arrayListD != null) {
                    int size13 = arrayListD.size();
                    for (int i27 = 0; i27 < size13; i27++) {
                        C5911ly1 c5911ly3 = (C5911ly1) arrayListD.get(i27);
                        AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) c5911ly3.O;
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) c5911ly3.P;
                        AbstractC4112fE1.e(abstractC4112fE1, abstractC4380gE1, interfaceC0035Ai0 != null ? ((WB0) interfaceC0035Ai0.a()).a : 0L);
                    }
                }
                return UG2.a;
            case 12:
                try {
                    ((LocationManager) this.Q).removeUpdates((LQ0) this.R);
                    break;
                } catch (Throwable unused2) {
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                ZR0 zr0 = (ZR0) this.Q;
                long jB = zr0 != null ? AbstractC8452vS0.b(zr0) : C8427vM.d;
                long j2 = C8427vM.d;
                long jD = interfaceC2990b31.d();
                float fD = C2088Ub2.d(interfaceC2990b31.d()) * 0.2f;
                InterfaceC2990b30.d0(interfaceC2990b31, j2, 0L, jD, AbstractC6923pj1.a(fD, fD), null, 240);
                long jD2 = interfaceC2990b31.d();
                float fD2 = C2088Ub2.d(interfaceC2990b31.d()) * 0.2f;
                InterfaceC2990b30.d0(interfaceC2990b31, jB, 0L, jD2, AbstractC6923pj1.a(fD2, fD2), new C8279un2(C2088Ub2.d(interfaceC2990b31.d()) * 0.09f, 0.0f, 0, 0, null, 30), 224);
                float fD3 = C2088Ub2.d(interfaceC2990b31.d()) * 0.09f;
                float fD4 = C2088Ub2.d(interfaceC2990b31.d());
                C8322uy1 c8322uy1 = (C8322uy1) this.R;
                switch (AbstractC9316yf3.i(c8322uy1.h(), 0, 6)) {
                    case 1:
                        listSingletonList = Collections.singletonList(new C5911ly1(Float.valueOf(0.5f), Float.valueOf(0.5f)));
                        break;
                    case 2:
                        listSingletonList = AbstractC6820pM.i(new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 3:
                        listSingletonList = AbstractC6820pM.i(new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C5911ly1(Float.valueOf(0.5f), Float.valueOf(0.5f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 4:
                        listSingletonList = AbstractC6820pM.i(new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.28f)), new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.72f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 5:
                        listSingletonList = AbstractC6820pM.i(new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.28f)), new C5911ly1(Float.valueOf(0.5f), Float.valueOf(0.5f)), new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.72f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 6:
                        listSingletonList = AbstractC6820pM.i(new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.25f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.25f)), new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.5f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.5f)), new C5911ly1(Float.valueOf(0.28f), Float.valueOf(0.75f)), new C5911ly1(Float.valueOf(0.72f), Float.valueOf(0.75f)));
                        break;
                    default:
                        listSingletonList = Q50.O;
                        break;
                }
                long jD3 = Qh3.d((c8322uy1.h() == 1 || c8322uy1.h() == 4) ? 4292030255L : 4280427042L);
                for (C5911ly1 c5911ly4 : listSingletonList) {
                    interfaceC2990b31.G(jD3, fD3, (120 & 4) != 0 ? interfaceC2990b31.b0() : R73.a(((Number) c5911ly4.O).floatValue() * fD4, ((Number) c5911ly4.P).floatValue() * fD4), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C5911ly1 c5911ly5 = (C5911ly1) obj;
                int iIntValue = ((Number) c5911ly5.O).intValue();
                int iIntValue2 = ((Number) c5911ly5.P).intValue();
                String strB = ((YT0) this.Q).b(iIntValue);
                int iOrdinal = ((FT0) this.R).c(iIntValue).ordinal();
                if (iOrdinal == 0) {
                    str = "laal";
                } else if (iOrdinal == 1) {
                    str = "hari";
                } else if (iOrdinal == 2) {
                    str = "peeli";
                } else {
                    if (iOrdinal != 3) {
                        throw new C6288nN();
                    }
                    str = "neeli";
                }
                return NK.g(strB, " ", AbstractC6494o8.k(str, iIntValue2 + 1, " goti "));
            case TYPE_SFIXED32_VALUE:
                return c(obj);
            case 16:
                String str3 = (String) obj;
                BW0 bw0 = (BW0) this.Q;
                bw0.i.k(str3);
                bw0.e.c((String) this.R, str3);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                InterfaceC4780hj0 interfaceC4780hj0 = (InterfaceC4780hj0) obj;
                C1404Nm2 c1404Nm2 = (C1404Nm2) this.R;
                String str4 = c1404Nm2.a;
                GD0 gd0 = MayaForegroundService.T5;
                MayaForegroundService mayaForegroundService = (MayaForegroundService) this.Q;
                mayaForegroundService.getClass();
                C3709dj0 c3709dj0 = interfaceC4780hj0 instanceof C3709dj0 ? (C3709dj0) interfaceC4780hj0 : null;
                C3639dU c3639dU = mayaForegroundService.O;
                String str5 = c1404Nm2.b;
                if (c3709dj0 == null) {
                    C3976ej0 c3976ej0 = interfaceC4780hj0 instanceof C3976ej0 ? (C3976ej0) interfaceC4780hj0 : null;
                    AbstractC5030if3.f(c3639dU, null, 0, new C3536d51(mayaForegroundService, str5, c3976ej0 != null ? c3976ej0.a : null, null), 3);
                } else {
                    AbstractC5030if3.f(c3639dU, null, 0, new C4071f51(mayaForegroundService, str4, str5, c3709dj0, null), 3);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((InterfaceC0555Fi0) this.Q).j((C5020id2) this.R, bool2);
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC6123mk1) this.R).setValue(new C5911ly1((C5286jd2) this.Q, (C5020id2) obj));
                return UG2.a;
            case 20:
                J91 j91 = (J91) obj;
                if (AbstractC8011tn2.n(j91.b, (String) this.Q)) {
                    if (j91.a != ((J91) this.R).a) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 21:
                return (InterfaceC8130uE2) ((C6255nE2) this.Q).d.k(new C7681sa1((InterfaceC7594sE2) obj, (H7) this.R));
            case 22:
                return new C1954Su0(((C3937eb1) this.Q).a, (InterfaceC7594sE2) obj, C9557za1.V, (List) this.R);
            case 23:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                ((InterfaceC0555Fi0) this.Q).j(((C0854If) this.R).a, bool3);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                QU1 qu1 = (QU1) obj;
                float fI = ((C6343na2) this.Q).c.i();
                float fB = C2088Ub2.b(qu1.f0);
                if (!Float.isNaN(fI) && !Float.isNaN(fB) && fB != 0.0f) {
                    float fFloatValue = ((Number) ((C2505Yc) this.R).d()).floatValue();
                    qu1.i(AbstractC1383Nh1.d(qu1, fFloatValue));
                    qu1.l(AbstractC1383Nh1.e(qu1, fFloatValue));
                    qu1.s(Ub3.a(0.5f, (fI + fB) / fB));
                }
                return UG2.a;
            case 25:
                C5060im1 c5060im1 = (C5060im1) obj;
                C4525gm1 c4525gm1 = c5060im1.a;
                c4525gm1.e = 0;
                c4525gm1.f = 0;
                c4525gm1.g = -1;
                c4525gm1.h = -1;
                AbstractC2439Xl1 abstractC2439Xl2 = (AbstractC2439Xl1) this.Q;
                if (abstractC2439Xl2 instanceof C2647Zl1) {
                    int i28 = AbstractC2439Xl1.W;
                    Iterator it = Z42.h(abstractC2439Xl2, C0880Il1.U).iterator();
                    do {
                        boolean zHasNext = it.hasNext();
                        C3454cm1 c3454cm1 = (C3454cm1) this.R;
                        if (zHasNext) {
                            abstractC2439Xl1 = (AbstractC2439Xl1) it.next();
                            abstractC2439Xl1F = c3454cm1.f();
                        } else {
                            int i29 = C2647Zl1.b0;
                            C2647Zl1 c2647Zl1 = c3454cm1.c;
                            if (c2647Zl1 == null) {
                                throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
                            }
                            c5060im1.c = L63.b(c2647Zl1).U;
                            c5060im1.e = false;
                            c5060im1.f = true;
                        }
                    } while (!AbstractC2894ag3.b(abstractC2439Xl1, abstractC2439Xl1F != null ? abstractC2439Xl1F.P : null));
                }
                return UG2.a;
            case 26:
                C3454cm1 c3454cm2 = (C3454cm1) this.Q;
                InterfaceC6289nN0 interfaceC6289nN0 = c3454cm2.o;
                InterfaceC6289nN0 interfaceC6289nN1 = (InterfaceC6289nN0) this.R;
                if (!interfaceC6289nN1.equals(interfaceC6289nN0)) {
                    InterfaceC6289nN0 interfaceC6289nN2 = c3454cm2.o;
                    C9138y1 c9138y1 = c3454cm2.s;
                    if (interfaceC6289nN2 != null && (c6825pN0F = interfaceC6289nN2.f()) != null) {
                        c6825pN0F.f(c9138y1);
                    }
                    c3454cm2.o = interfaceC6289nN1;
                    interfaceC6289nN1.f().a(c9138y1);
                }
                return new C2501Yb(i8);
            case 27:
                return new C0938Ja(5, (InterfaceC2232Vl2) this.Q, (ZP) this.R);
            case 28:
                QU1 qu2 = (QU1) obj;
                C9184yA0 c9184yA1 = (C9184yA0) ((InterfaceC2232Vl2) this.R);
                qu2.i(((Number) c9184yA1.R.getValue()).floatValue());
                qu2.l(((Number) c9184yA1.R.getValue()).floatValue());
                qu2.t((((Number) c9184yA1.R.getValue()).floatValue() - 1.04f) * (-C2088Ub2.d(qu2.f0)) * 0.35f);
                qu2.v((((Number) c9184yA1.R.getValue()).floatValue() - 1.04f) * (-C2088Ub2.b(qu2.f0)) * 0.12f);
                qu2.b(((Number) ((C2505Yc) this.Q).d()).floatValue());
                return UG2.a;
            default:
                AbstractC5030if3.f(C2363Ws1.g, null, 0, new C2259Vs1((A12) this.R, (String) obj, (Context) this.Q, null), 3);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1562Pa0(WU wu, LocationManager locationManager, LQ0 lq0) {
        super(1);
        this.P = 12;
        this.Q = locationManager;
        this.R = lq0;
    }
}
