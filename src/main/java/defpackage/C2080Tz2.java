package defpackage;

import android.app.Activity;
import android.content.ClipDescription;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Tz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2080Tz2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2080Tz2(int i, Object obj, Object obj2) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0396  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        InterfaceC6268nI interfaceC6268nI;
        CharSequence className;
        CharSequence text;
        String string;
        int i = 3;
        int i2 = 6;
        Activity activity = null;
        int i3 = 2;
        int i4 = 4;
        int i5 = 18;
        boolean z2 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z3 = false;
        b = 0;
        byte b = 0;
        int i6 = 1;
        switch (this.P) {
            case 0:
                AbstractC3934ea3.b((InterfaceC2990b30) obj, (AbstractC2959aw1) this.R, ((InterfaceC9499zM) this.Q).a());
                return UG2.a;
            case 1:
                C2369Wu c2369Wu = (C2369Wu) obj;
                return c2369Wu.b(new C2265Vu(z2 ? 1 : 0, new C2080Tz2(z2 ? 1 : 0, ((E92) this.R).n(c2369Wu.O.d(), c2369Wu.O.getLayoutDirection(), c2369Wu), (C1352Mz2) ((InterfaceC9499zM) this.Q))));
            case 2:
                return new C0938Ja(7, (InterfaceC6123mk1) this.R, (C1703Qj1) this.Q);
            case 3:
                VT vt = (VT) obj;
                C4901iA2 c4901iA2 = (C4901iA2) this.R;
                boolean z4 = c4901iA2.f instanceof C0412Dy1;
                boolean z5 = !SA2.b(c4901iA2.l().b);
                C9126xy1 c9126xy1 = c4901iA2.k;
                boolean z6 = z5 && ((Boolean) c9126xy1.getValue()).booleanValue() && !z4;
                C7524s c7524s = new C7524s(i6, i5);
                C2836aU c2836aU = (C2836aU) this.Q;
                VT.b(vt, c7524s, z6, new C5971mA2(c2836aU, c4901iA2, z2 ? 1 : 0));
                VT.b(vt, new C7524s(i3, i5), z5 && !z4, new C5971mA2(c2836aU, c4901iA2, i6));
                if (!((Boolean) c9126xy1.getValue()).booleanValue() || (interfaceC6268nI = c4901iA2.g) == null) {
                    z = false;
                } else {
                    ClipDescription primaryClipDescription = ((U9) interfaceC6268nI).a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                VT.b(vt, new C7524s(i, i5), z, new C5971mA2(c2836aU, c4901iA2, i3));
                VT.b(vt, new C7524s(i4, i5), SA2.c(c4901iA2.l().b) != c4901iA2.l().a.O.length(), new C5971mA2(c2836aU, c4901iA2, i));
                return UG2.a;
            case 4:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                List list = (List) this.R;
                if (list != null) {
                    int size = list.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        C5911ly1 c5911ly1 = (C5911ly1) list.get(i7);
                        AbstractC4112fE1.e(abstractC4112fE1, (AbstractC4380gE1) c5911ly1.O, ((WB0) c5911ly1.P).a);
                    }
                }
                List list2 = (List) this.Q;
                if (list2 != null) {
                    int size2 = list2.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        C5911ly1 c5911ly2 = (C5911ly1) list2.get(i8);
                        AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) c5911ly2.O;
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) c5911ly2.P;
                        AbstractC4112fE1.e(abstractC4112fE1, abstractC4380gE1, interfaceC0035Ai0 != null ? ((WB0) interfaceC0035Ai0.a()).a : 0L);
                    }
                }
                return UG2.a;
            case 5:
                C4105fC2 c4105fC2 = (C4105fC2) obj;
                ((C5443kC2) this.R).getClass();
                List listD0 = AbstractC5868ln2.d0(c4105fC2.a, new char[]{'_'}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listD0) {
                    if (((String) obj2).length() >= 4) {
                        arrayList.add(obj2);
                    }
                }
                int i9 = 0;
                for (String str : (Set) this.Q) {
                    if (str.length() >= 4) {
                        Iterator it = arrayList.iterator();
                        int i10 = 0;
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            Map map = C5443kC2.d;
                            if (zHasNext) {
                                String str2 = (String) it.next();
                                int i11 = (AbstractC8011tn2.u(str2, str, false) || AbstractC8011tn2.u(str, str2, false)) ? 6 : UF0.j(str2, str) ? 5 : 0;
                                if (i11 > i10) {
                                    i10 = i11;
                                }
                            } else {
                                if (i10 == 0) {
                                    for (String str3 : c4105fC2.d) {
                                        if (str3.length() >= 4 && (AbstractC8011tn2.u(str3, str, false) || AbstractC8011tn2.u(str, str3, false) || UF0.j(str3, str))) {
                                            i10 = 2;
                                        }
                                    }
                                }
                                i9 += i10;
                            }
                        }
                    }
                }
                return new C4909iC2(i9, 0, false);
            case 6:
                AbstractC5030if3.f((WU) this.R, null, 4, new NE2((OE2) this.Q, null), 1);
                return new C2501Yb(i2);
            case 7:
                OE2 oe2 = (OE2) this.R;
                C2628Zg2 c2628Zg2 = oe2.j;
                OE2 oe3 = (OE2) this.Q;
                c2628Zg2.add(oe3);
                return new C0938Ja(9, oe2, oe3);
            case 8:
                return new C0938Ja(10, (OE2) this.R, (JE2) this.Q);
            case 9:
                OE2 oe4 = (OE2) this.R;
                C2628Zg2 c2628Zg3 = oe4.i;
                ME2 me2 = (ME2) this.Q;
                c2628Zg3.add(me2);
                return new C0938Ja(11, oe4, me2);
            case 10:
                InterfaceC5995mG2 interfaceC5995mG2 = (InterfaceC5995mG2) obj;
                NY ny = (NY) this.R;
                C8128uE0 c8128uE0 = (C8128uE0) ny.P;
                C5191jG2 c5191jG2 = (C5191jG2) this.Q;
                synchronized (c8128uE0) {
                    try {
                        if (interfaceC5995mG2.a()) {
                            ((C9369ys0) ny.Q).e(c5191jG2, interfaceC5995mG2);
                        } else {
                            ((C9369ys0) ny.Q).h(c5191jG2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return UG2.a;
            case 11:
                return new C0938Ja(12, (MediaPlayer[]) this.R, (InterfaceC6123mk1) this.Q);
            case 12:
                ((Number) obj).longValue();
                C3326cI2 c3326cI2 = (C3326cI2) this.R;
                float f = c3326cI2.e;
                c3326cI2.e = 0.0f;
                ((InterfaceC0139Bi0) this.Q).k(Float.valueOf(f));
                return UG2.a;
            case TYPE_UINT32_VALUE:
                TK2 tk2 = (TK2) this.Q;
                UK2 uk2 = (UK2) this.R;
                uk2.post(new RunnableC3524d3(uk2, tk2, (SurfaceTexture) obj, 22));
                return UG2.a;
            case TYPE_ENUM_VALUE:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Context context = (Context) this.R;
                Context baseContext = context;
                while (true) {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else if (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                if (activity != null && AbstractC4986iW.m(activity, "android.permission.RECORD_AUDIO")) {
                    b = 1;
                }
                if (!zBooleanValue && b == 0) {
                    AbstractC6761p73.a(context);
                }
                C3626dQ2.a.d(context, (EnumC4161fQ2) this.Q, true, "card");
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                Map.Entry entry = (Map.Entry) obj;
                String str4 = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                String str5 = num.intValue() > 1 ? "aakhri " : "";
                String str6 = ((SimpleDateFormat) this.R).format(new Date(((Number) ((HashMap) this.Q).get(str4)).longValue()));
                StringBuilder sb = new StringBuilder();
                sb.append(str4);
                sb.append(" ");
                sb.append(num);
                sb.append(" baar (");
                sb.append(str5);
                return NK.h(sb, str6, ")");
            case 16:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo.isEditable() && (((className = accessibilityNodeInfo.getClassName()) == null || (string = className.toString()) == null || !AbstractC5868ln2.x(string, "ImageView", false)) && (text = accessibilityNodeInfo.getText()) != null && !AbstractC8011tn2.o(text))) {
                    ((ET2) this.R).getClass();
                    if (ET2.n((MayaAccessibilityService) this.Q, accessibilityNodeInfo)) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
            case TYPE_SINT32_VALUE:
                C7930tV2 c7930tV2 = (C7930tV2) this.R;
                int i12 = c7930tV2.t;
                View view = (View) this.Q;
                if (i12 == 0) {
                    Field field = EL2.a;
                    ZA0 za0 = c7930tV2.u;
                    AbstractC8694wL2.u(view, za0);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(za0);
                    EL2.f(view, za0);
                }
                c7930tV2.t++;
                return new C0938Ja(13, c7930tV2, view);
            default:
                C2860aa c2860aa = (C2860aa) obj;
                LW2 lw2 = (LW2) this.R;
                if (!lw2.Q) {
                    C6825pN0 c6825pN0F = c2860aa.a.f();
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.Q;
                    lw2.S = interfaceC0555Fi0;
                    if (lw2.R == null) {
                        lw2.R = c6825pN0F;
                        c6825pN0F.a(lw2);
                    } else if (c6825pN0F.d.a(EnumC3344cN0.Q)) {
                        lw2.P.b(new JN(new KW2(lw2, interfaceC0555Fi0, i6), true, -2000640158));
                    }
                }
                return UG2.a;
        }
    }
}
