package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Hh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0761Hh2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0761Hh2(InterfaceC0035Ai0 interfaceC0035Ai0, Context context, String str) {
        super(0);
        this.P = 11;
        this.Q = interfaceC0035Ai0;
        this.S = context;
        this.R = str;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0212  */
    /* JADX WARN: Code duplicated, block: B:123:0x0237  */
    /* JADX WARN: Code duplicated, block: B:124:0x0239  */
    /* JADX WARN: Code duplicated, block: B:127:0x0244  */
    /* JADX WARN: Code duplicated, block: B:257:0x059a  */
    /* JADX WARN: Code duplicated, block: B:314:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bd  */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Boolean bool;
        Object nu1;
        int i;
        String string;
        C5911ly1 c5911ly1;
        boolean zX;
        int i2 = 10;
        boolean z = true;
        switch (this.P) {
            case 0:
                C9632zr c9632zr = (C9632zr) this.S;
                String str = (String) this.R;
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.Q;
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService.i(new C0317Da2(str, mayaAccessibilityService, c9632zr, 5)));
                if (accessibilityNodeInfo == null) {
                    return null;
                }
                try {
                    accessibilityNodeInfo.refresh();
                    break;
                } catch (Throwable unused) {
                }
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                String string2 = contentDescription != null ? contentDescription.toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                String lowerCase = AbstractC5868ln2.s0(string2).toString().toLowerCase(Locale.ROOT);
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != -840447568) {
                    if (iHashCode != 3321751) {
                        if (iHashCode == 102974381 && lowerCase.equals("liked")) {
                            bool = Boolean.TRUE;
                        }
                    } else if (lowerCase.equals("like")) {
                        bool = Boolean.FALSE;
                    }
                    bool = null;
                } else if (lowerCase.equals("unlike")) {
                    bool = Boolean.TRUE;
                } else {
                    bool = null;
                }
                if (bool == null || !bool.booleanValue()) {
                    return null;
                }
                return bool;
            case 1:
                EnumC2778aF1 enumC2778aF1 = (EnumC2778aF1) this.Q;
                ((InterfaceC6123mk1) this.S).setValue(enumC2778aF1.name());
                ((C2528Yh2) this.R).a.edit().putString("default_platform", enumC2778aF1.name()).apply();
                return UG2.a;
            case 2:
                ((C2528Yh2) this.Q).e(Q50.O);
                Z03.j((Context) this.R);
                ((InterfaceC6123mk1) this.S).setValue(0);
                return UG2.a;
            case 3:
                ((InterfaceC6123mk1) this.R).setValue((C5013ic0) this.Q);
                ((InterfaceC6123mk1) this.S).setValue(Boolean.TRUE);
                return UG2.a;
            case 4:
                return new C5719lE2((String) this.R, (List) this.Q, ((C4522gl2) this.S).l);
            case 5:
                EnumC3746ds2 enumC3746ds2 = EnumC3746ds2.P;
                EnumC3746ds2 enumC3746ds3 = (EnumC3746ds2) this.Q;
                if (enumC3746ds3 == enumC3746ds2) {
                    ((InterfaceC0035Ai0) this.R).a();
                } else {
                    ((InterfaceC0139Bi0) this.S).k(enumC3746ds3);
                }
                return UG2.a;
            case 6:
                NN0 nn0 = (NN0) ((C0846Id) this.R).a;
                C0426Ec c0426Ec = (C0426Ec) this.S;
                ((LA2) this.Q).getClass();
                if (nn0 instanceof MN0) {
                    nn0.getClass();
                    try {
                        c0426Ec.a(((MN0) nn0).a);
                        break;
                    } catch (IllegalArgumentException unused2) {
                    }
                } else if (nn0 instanceof LN0) {
                    nn0.getClass();
                }
                return UG2.a;
            case 7:
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                EnumC7858tD2 enumC7858tD2 = (EnumC7858tD2) this.Q;
                interfaceC6123mk1.setValue(enumC7858tD2);
                ((FD2) this.R).b.edit().putString("sensitivity", enumC7858tD2.O).apply();
                return UG2.a;
            case 8:
                AbstractC8229uc3.b((Context) this.R, (InterfaceC6123mk1) this.S, (EnumC8942xG2) this.Q);
                return UG2.a;
            case 9:
                Context context = (Context) this.Q;
                SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, context, "maya_agentic");
                editorD.putString("ultra_voice", ((FG2) this.R).O);
                editorD.apply();
                K7 k7 = K7.d;
                k7.a();
                SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                editorEdit.putString("voice", "ultra");
                editorEdit.apply();
                k7.a();
                ((InterfaceC0035Ai0) this.S).a();
                return UG2.a;
            case 10:
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.R;
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                    AbstractC5030if3.f((WU) this.Q, null, 0, new C3861eI2((C8682wI2) this.S, interfaceC6123mk2, null), 3);
                }
                return UG2.a;
            case 11:
                try {
                    ((Context) this.S).startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) this.R)).addFlags(268435456));
                    break;
                } catch (Throwable unused3) {
                }
                ((InterfaceC0035Ai0) this.Q).a();
                return UG2.a;
            case 12:
                MediaPlayer mediaPlayer = (MediaPlayer) this.R;
                try {
                    mediaPlayer.reset();
                    break;
                } catch (Throwable unused4) {
                }
                try {
                    mediaPlayer.release();
                    break;
                } catch (Throwable unused5) {
                }
                UK2 uk2 = (UK2) this.Q;
                uk2.g0.post(new PO1(i2, (TK2) this.S, uk2));
                return UG2.a;
            case TYPE_UINT32_VALUE:
                L l = (L) this.Q;
                l.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC7679sa) this.R);
                Ac3.f(l).a.remove((C2485Xx) this.S);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                Context context2 = (Context) this.S;
                UM2 um2 = new UM2(context2, null);
                WU wu = (WU) this.Q;
                AbstractC5030if3.f(wu, null, 0, um2, 3);
                if (AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(((C5412k6) this.R).b).toString(), '/'), "maya-plan://agentic")) {
                    AbstractC5030if3.f(wu, null, 0, new VM2(context2, null), 3);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.R;
                if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                    ((C4961iP2) this.Q).d();
                    ((InterfaceC6123mk1) this.S).setValue(null);
                }
                interfaceC6123mk3.setValue(Boolean.valueOf(!((Boolean) interfaceC6123mk3.getValue()).booleanValue()));
                return UG2.a;
            case 16:
                ((InterfaceC0555Fi0) this.Q).j((EnumC4104fC1) ((InterfaceC6123mk1) this.S).getValue(), ((YO2) this.R).a);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                Context context3 = (Context) this.Q;
                boolean z2 = AbstractC4986iW.d(context3, "android.permission.RECORD_AUDIO") != 0;
                EnumC4161fQ2 enumC4161fQ2 = EnumC4161fQ2.MIC_PERMISSION;
                Object obj = UG2.a;
                EnumC4161fQ2 enumC4161fQ3 = (EnumC4161fQ2) this.R;
                if (enumC4161fQ3 == enumC4161fQ2 && z2) {
                    try {
                        ((BU0) this.S).f("android.permission.RECORD_AUDIO");
                        nu1 = obj;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (!(!(nu1 instanceof NU1))) {
                        C3626dQ2.a.d(context3, enumC4161fQ3, AbstractC6761p73.a(context3), "card");
                    }
                } else {
                    C3626dQ2.a.d(context3, enumC4161fQ3, C3626dQ2.a(context3, enumC4161fQ3), "card");
                }
                return obj;
            case TYPE_SINT64_VALUE:
                ET2 et2 = (ET2) this.R;
                MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) this.Q;
                if (et2.h(mayaAccessibilityService2) == null || (((VS2) this.S) == VS2.O && et2.B(mayaAccessibilityService2).isEmpty())) {
                    return Boolean.TRUE;
                }
                return null;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                VS2 vs2S = ((ET2) this.R).S((MayaAccessibilityService) this.Q);
                if (vs2S == null) {
                    return null;
                }
                if (vs2S != VS2.Q || ((C5230jQ1) this.S).O > 0) {
                    return vs2S;
                }
                return null;
            case 20:
                ((QT2) this.R).getClass();
                C5779lT2 c5779lT2 = C5779lT2.T;
                MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) this.Q;
                ArrayList arrayListI = mayaAccessibilityService3.i(c5779lT2);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : arrayListI) {
                    if (mayaAccessibilityService3.y((AccessibilityNodeInfo) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList<AccessibilityNodeInfo> arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj3;
                    Rect rect = (Rect) this.S;
                    if (rect == null || !AbstractC2894ag3.b(MayaAccessibilityService.d(accessibilityNodeInfo2), rect)) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (AccessibilityNodeInfo accessibilityNodeInfo3 : arrayList2) {
                    CharSequence text = accessibilityNodeInfo3.getText();
                    if (text == null || (string = text.toString()) == null) {
                        CharSequence contentDescription2 = accessibilityNodeInfo3.getContentDescription();
                        string = contentDescription2 != null ? contentDescription2.toString() : null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    String string3 = AbstractC5868ln2.s0(string).toString();
                    if (string3.length() != 0) {
                        if (string3.length() > 40) {
                            CharSequence className = accessibilityNodeInfo3.getClassName();
                            String string4 = className != null ? className.toString() : null;
                            if (string4 == null) {
                                string4 = "";
                            }
                            if (AbstractC5868ln2.x(string4, "Button", false)) {
                                zX = true;
                            } else {
                                String viewIdResourceName = accessibilityNodeInfo3.getViewIdResourceName();
                                zX = AbstractC5868ln2.x(viewIdResourceName != null ? viewIdResourceName : "", "button", false);
                            }
                        } else {
                            zX = true;
                        }
                        if (zX) {
                            c5911ly1 = new C5911ly1(string3, accessibilityNodeInfo3);
                        } else {
                            c5911ly1 = null;
                        }
                    } else {
                        c5911ly1 = null;
                    }
                    if (c5911ly1 != null) {
                        arrayList3.add(c5911ly1);
                    }
                }
                Set set = CY.a;
                ArrayList<String> arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add((String) ((C5911ly1) it.next()).O);
                }
                boolean zIsEmpty = arrayList4.isEmpty();
                Set set2 = CY.a;
                if (zIsEmpty) {
                    if (arrayList4.isEmpty()) {
                        i = 0;
                    } else {
                        i = 0;
                        for (String str2 : arrayList4) {
                            if (!CY.b(str2) || CY.c(str2)) {
                                i++;
                                if (i >= 0) {
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                    }
                    if (i < 2) {
                        z = false;
                    }
                } else {
                    Iterator it2 = arrayList4.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            if (arrayList4.isEmpty()) {
                                i = 0;
                            } else {
                                i = 0;
                                while (r0.hasNext()) {
                                    if (!CY.b(str2)) {
                                    }
                                    i++;
                                    if (i >= 0) {
                                        AbstractC6820pM.p();
                                        throw null;
                                    }
                                }
                            }
                            if (i < 2) {
                                z = false;
                            }
                        } else if (CY.a((String) it2.next())) {
                            if (arrayList4.isEmpty()) {
                                z = false;
                            } else {
                                for (String str3 : arrayList4) {
                                    if (CY.b(str3) || CY.c(str3)) {
                                    }
                                }
                                z = false;
                            }
                        }
                    }
                }
                if (z) {
                    return arrayList3;
                }
                return null;
            case 21:
                ((QT2) this.S).getClass();
                return QT2.b((MayaAccessibilityService) this.Q, (String) this.R);
            case 22:
                C9261yT1 c9261yT1 = (C9261yT1) this.Q;
                String str4 = (String) this.R;
                synchronized (c9261yT1.b) {
                    try {
                        c9261yT1.e();
                        int size = c9261yT1.c.size();
                        AbstractC8159uM.w(c9261yT1.c, new BY0(str4, 26), true);
                        if (c9261yT1.c.size() != size) {
                            c9261yT1.f();
                        }
                        c9261yT1.c.size();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ((InterfaceC6123mk1) this.S).setValue(((C9261yT1) this.Q).c());
                return UG2.a;
            case 23:
                C9261yT1 c9261yT2 = (C9261yT1) this.Q;
                String str5 = (String) ((InterfaceC6123mk1) this.R).getValue();
                synchronized (c9261yT2.b) {
                    c9261yT2.e();
                    String string5 = AbstractC5868ln2.s0(str5).toString();
                    if (string5.length() != 0) {
                        ArrayList arrayList5 = c9261yT2.c;
                        if (!arrayList5.isEmpty()) {
                            Iterator it3 = arrayList5.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC8011tn2.n((String) it3.next(), string5)) {
                                }
                            }
                        }
                        c9261yT2.c.add(string5);
                        c9261yT2.f();
                    }
                }
                ((InterfaceC6123mk1) this.R).setValue("");
                ((InterfaceC6123mk1) this.S).setValue(((C9261yT1) this.Q).c());
                return UG2.a;
            default:
                String str6 = ((C9529zT1) this.R).a;
                C9261yT1 c9261yT3 = (C9261yT1) this.Q;
                c9261yT3.a(str6);
                ((InterfaceC6123mk1) this.S).setValue(c9261yT3.h());
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0761Hh2(QT2 qt2, MayaAccessibilityService mayaAccessibilityService, String str) {
        super(0);
        this.P = 21;
        this.S = qt2;
        this.Q = mayaAccessibilityService;
        this.R = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0761Hh2(MayaAccessibilityService mayaAccessibilityService, String str, C9632zr c9632zr, C1488Oh2 c1488Oh2) {
        super(0);
        this.P = 0;
        this.Q = mayaAccessibilityService;
        this.R = str;
        this.S = c9632zr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0761Hh2(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0761Hh2(Object obj, Object obj2, Object obj3, int i, boolean z) {
        super(0);
        this.P = i;
        this.R = obj;
        this.Q = obj2;
        this.S = obj3;
    }
}
