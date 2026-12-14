package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: qM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7091qM2 extends HH0 implements InterfaceC0139Bi0 {
    public static final C7091qM2 Q = new C7091qM2(1, 0);
    public static final C7091qM2 R = new C7091qM2(1, 1);
    public static final C7091qM2 S = new C7091qM2(1, 2);
    public static final C7091qM2 T = new C7091qM2(1, 3);
    public static final C7091qM2 U = new C7091qM2(1, 4);
    public static final C7091qM2 V = new C7091qM2(1, 5);
    public static final C7091qM2 W = new C7091qM2(1, 6);
    public static final C7091qM2 X = new C7091qM2(1, 7);
    public static final C7091qM2 Y = new C7091qM2(1, 8);
    public static final C7091qM2 Z = new C7091qM2(1, 9);
    public static final C7091qM2 a0 = new C7091qM2(1, 10);
    public static final C7091qM2 b0 = new C7091qM2(1, 11);
    public static final C7091qM2 c0 = new C7091qM2(1, 12);
    public static final C7091qM2 d0 = new C7091qM2(1, 13);
    public static final C7091qM2 e0 = new C7091qM2(1, 14);
    public static final C7091qM2 f0 = new C7091qM2(1, 15);
    public static final C7091qM2 g0 = new C7091qM2(1, 16);
    public static final C7091qM2 h0 = new C7091qM2(1, 17);
    public static final C7091qM2 i0 = new C7091qM2(1, 18);
    public static final C7091qM2 j0 = new C7091qM2(1, 19);
    public static final C7091qM2 k0 = new C7091qM2(1, 20);
    public static final C7091qM2 l0 = new C7091qM2(1, 21);
    public static final C7091qM2 m0 = new C7091qM2(1, 22);
    public static final C7091qM2 n0 = new C7091qM2(1, 23);
    public static final C7091qM2 o0 = new C7091qM2(1, 24);
    public static final C7091qM2 p0 = new C7091qM2(1, 25);
    public static final C7091qM2 q0 = new C7091qM2(1, 26);
    public static final C7091qM2 r0 = new C7091qM2(1, 27);
    public static final C7091qM2 s0 = new C7091qM2(1, 28);
    public static final C7091qM2 t0 = new C7091qM2(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7091qM2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:196:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[LOOP:0: B:61:0x00de->B:198:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        RQ2 rq2;
        RQ2 rq3;
        String str;
        List list;
        Iterator it;
        String string;
        String string2;
        CharSequence className;
        CharSequence text;
        String string3;
        UG2 ug2 = UG2.a;
        char c = 2;
        RQ2 rq4 = RQ2.R;
        char c2 = 3;
        RQ2 rq5 = RQ2.O;
        boolean z = false;
        switch (this.P) {
            case 0:
                Object parent = ((View) obj).getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                Object tag = ((View) obj).getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof InterfaceC0172Bq1) {
                    return (InterfaceC0172Bq1) tag;
                }
                return null;
            case 2:
                Object parent2 = ((View) obj).getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            case 3:
                Object tag2 = ((View) obj).getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag2 instanceof YX1) {
                    return (YX1) tag2;
                }
                return null;
            case 4:
                Object parent3 = ((View) obj).getParent();
                if (parent3 instanceof View) {
                    return (View) parent3;
                }
                return null;
            case 5:
                Object tag3 = ((View) obj).getTag(R.id.view_tree_view_model_store_owner);
                if (tag3 instanceof InterfaceC4413gM2) {
                    return (InterfaceC4413gM2) tag3;
                }
                return null;
            case 6:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 7:
                C7866tF2 c7866tF2 = (C7866tF2) obj;
                return c7866tF2.O + " (" + c7866tF2.P + ")";
            case 8:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 9:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 10:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 11:
                return Boolean.valueOf(!((EnumC7473rn0) obj).O);
            case 12:
                EnumC6124mk2 enumC6124mk2 = (EnumC6124mk2) obj;
                if (enumC6124mk2 == EnumC6124mk2.R) {
                    z = true;
                } else if (enumC6124mk2 == EnumC6124mk2.Q) {
                    C9238yN2 c9238yN2 = C9238yN2.a;
                    if (C9238yN2.y()) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case TYPE_UINT32_VALUE:
                C7866tF2 c7866tF3 = (C7866tF2) obj;
                return "- " + c7866tF3.O + " (" + c7866tF3.P + ")";
            case TYPE_ENUM_VALUE:
                C8702wN2 c8702wN2 = (C8702wN2) obj;
                StringBuilder sb = new StringBuilder("'");
                sb.append(c8702wN2.a);
                sb.append("' (");
                sb.append(c8702wN2.b);
                sb.append(") aur '");
                String str2 = c8702wN2.c;
                sb.append(str2);
                sb.append("' (");
                return AbstractC1329Mu.j(sb, c8702wN2.d, ") ki saved awaaz bahut milti hai, main dono me farq nahi kar paati: '", str2, " ki awaaz hatao' ya Settings → Voice Guardian me ek hatao.");
            case TYPE_SFIXED32_VALUE:
                C3885eO2 c3885eO2 = (C3885eO2) obj;
                return c3885eO2.a + ":" + c3885eO2.b;
            case 16:
                return ug2;
            case TYPE_SINT32_VALUE:
                String str3 = (String) obj;
                return AbstractC8011tn2.u(str3, "\n", false) ? str3 : "\n".concat(str3);
            case TYPE_SINT64_VALUE:
                GO2 go2 = (GO2) obj;
                return Boolean.valueOf(!((go2 instanceof DO2) || (go2 instanceof FO2) || (go2 instanceof CO2)));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                SQ2 sq2 = (SQ2) obj;
                RQ2 rq6 = sq2.a;
                if (rq6 == rq5 || (rq2 = sq2.b) == rq5) {
                    c2 = 1;
                } else if (sq2.c > 0) {
                    if (rq6 == rq4 || rq2 == rq4) {
                        c2 = 1;
                    } else {
                        c2 = 2;
                    }
                }
                return Boolean.valueOf(!(c2 == 2));
            case 20:
                SQ2 sq3 = (SQ2) obj;
                RQ2 rq7 = sq3.a;
                if (rq7 == rq5 || (rq3 = sq3.b) == rq5) {
                    c = 1;
                } else if (sq3.c <= 0) {
                    c = 3;
                } else if (rq7 == rq4 || rq3 == rq4) {
                    c = 1;
                }
                return Boolean.valueOf(!(c != 3));
            case 21:
                return Boolean.valueOf(Xf3.c((String) obj) != null);
            case 22:
                ZQ2 zq2 = (ZQ2) obj;
                return AbstractC5868ln2.p0(80, "#" + zq2.a + " [" + zq2.b.O + "] " + zq2.c);
            case 23:
                ZQ2 zq3 = (ZQ2) obj;
                String str4 = zq3.b.O;
                String str5 = zq3.d;
                String strE = AbstractC8011tn2.o(str5) ^ true ? AbstractC6079mb1.e(" — '", str5, "'") : "";
                str = zq3.i ? "" : " (repeat)";
                StringBuilder sb2 = new StringBuilder("#");
                sb2.append(zq3.a);
                sb2.append(" [");
                sb2.append(str4);
                sb2.append("] ");
                return AbstractC1329Mu.i(zq3.c, strE, str, sb2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC5868ln2.s0(AbstractC5868ln2.p0(30, (String) obj).replace('\"', '\'').replace('\n', ' ')).toString();
            case 25:
                return "#" + ((C4973iS2) obj).a;
            case 26:
                return ((P12) obj).a();
            case 27:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                String lowerCase = viewIdResourceName != null ? viewIdResourceName.toLowerCase(Locale.ROOT) : null;
                if (lowerCase == null) {
                    lowerCase = "";
                }
                String strJ0 = AbstractC5868ln2.j0(lowerCase, '/', lowerCase);
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                String lowerCase2 = (contentDescription == null || (string = contentDescription.toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
                str = lowerCase2 != null ? lowerCase2 : "";
                List list2 = ET2.f;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    list = ET2.g;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                                z = true;
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                                z = true;
                            }
                        }
                    }
                } else {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            list = ET2.g;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                                    }
                                }
                            }
                        } else if (AbstractC5868ln2.x(strJ0, (String) it2.next(), false)) {
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 28:
                CharSequence contentDescription2 = ((AccessibilityNodeInfo) obj).getContentDescription();
                return Boolean.valueOf(AbstractC8011tn2.n((contentDescription2 == null || (string2 = contentDescription2.toString()) == null) ? null : AbstractC5868ln2.s0(string2).toString(), "Send"));
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo2.isEditable() && (((className = accessibilityNodeInfo2.getClassName()) == null || (string3 = className.toString()) == null || !AbstractC5868ln2.x(string3, "ImageView", false)) && (text = accessibilityNodeInfo2.getText()) != null && !AbstractC8011tn2.o(text))) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
