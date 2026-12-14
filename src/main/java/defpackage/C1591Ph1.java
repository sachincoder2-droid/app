package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.terminal.TerminalReelActivity;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ph1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1591Ph1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1591Ph1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0587  */
    /* JADX WARN: Code duplicated, block: B:23:0x0107  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v16, types: [android.media.MediaPlayer[], java.io.Serializable] */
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
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C5911ly1 c5911ly1;
        HD0 hd0;
        ED0 ed0A;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        String str;
        String string;
        String string2;
        Object nu1;
        Object nu2;
        String str2 = "";
        int i = 1;
        Object string3 = null;
        switch (this.P) {
            case 0:
                ((DialogC8788wh1) this.Q).g((InterfaceC0035Ai0) this.R, (C1487Oh1) this.S, (EnumC8144uI0) this.T);
                return UG2.a;
            case 1:
                String str3 = ((C5068io1) this.S).a;
                ((C8014to1) this.Q).getClass();
                AccessibilityNodeInfo accessibilityNodeInfoF = C8014to1.f((MayaAccessibilityService) this.R, str3);
                if (accessibilityNodeInfoF == null) {
                    return null;
                }
                CharSequence text = accessibilityNodeInfoF.getText();
                if ((text != null ? text.length() : 0) <= ((String) this.T).length() + 40) {
                    return accessibilityNodeInfoF;
                }
                return null;
            case 2:
                List list = AbstractC7482rp1.a;
                String lowerCase = AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.S).getValue()).toString().toLowerCase(Locale.ROOT);
                if (lowerCase.length() == 0) {
                    lowerCase = "other";
                }
                ((InterfaceC0659Gi0) this.Q).i((Map) this.R, lowerCase, AbstractC5868ln2.s0((String) ((InterfaceC6123mk1) this.T).getValue()).toString());
                return UG2.a;
            case 3:
                A12 a12 = (A12) this.R;
                try {
                    try {
                        AbstractC3946ed0.h((File) this.T);
                        break;
                    } catch (Throwable unused) {
                    }
                    C2363Ws1 c2363Ws1 = (C2363Ws1) this.Q;
                    String str4 = "TTS-LOCAL pack " + a12.a + " removed: " + ((String) this.S);
                    c2363Ws1.getClass();
                    C2363Ws1.s(str4);
                    return UG2.a;
                } finally {
                    C2363Ws1.i.remove(a12.a);
                }
            case 4:
                boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) ((InterfaceC2232Vl2) this.R)).getValue()).booleanValue();
                Context context = (Context) this.Q;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
                if (zBooleanValue || (AbstractC6230n83.c((InterfaceC6123mk1) this.S) && ((Boolean) interfaceC6123mk1.getValue()).booleanValue())) {
                    interfaceC6123mk1.setValue(Boolean.FALSE);
                    C2544Yl2 c2544Yl2 = C9106xt1.a;
                    C9106xt1.h(context, false);
                } else {
                    C2544Yl2 c2544Yl3 = C9106xt1.a;
                    C9106xt1.h(context, true);
                }
                return UG2.a;
            case 5:
                SF1 sf1 = (SF1) this.Q;
                boolean z = sf1 instanceof QF1;
                String str5 = (String) this.S;
                C5730lH1 c5730lH1 = (C5730lH1) this.R;
                if (z) {
                    List list2 = KH1.a;
                    JSONObject jSONObject = ((QF1) sf1).a;
                    String strU = KH1.u("invite", jSONObject);
                    if (strU == null) {
                        c5911ly1 = null;
                    } else {
                        Object objT = KH1.t(jSONObject);
                        Object obj = str2;
                        if (objT != null) {
                            obj = objT;
                        }
                        c5911ly1 = new C5911ly1(strU, obj);
                    }
                    if (c5911ly1 != null) {
                        C0440Ef1 c0440Ef1 = c5730lH1.y;
                        Object obj2 = c5911ly1.O;
                        String str6 = (String) obj2;
                        String str7 = (String) c5911ly1.P;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        LinkedHashMap linkedHashMap = c0440Ef1.a;
                        ED0 ed0 = (ED0) linkedHashMap.remove(str5);
                        if (ed0 != null) {
                            ED0 ed1 = (ED0) linkedHashMap.get(str6);
                            HD0.Q.getClass();
                            HD0 hd0S = GD0.s(str7);
                            if (hd0S == null) {
                                hd0 = HD0.T;
                            } else {
                                string3 = (!hd0S.P || ed1 == null) ? hd0S : null;
                                if (string3 == null) {
                                    hd0 = HD0.T;
                                } else {
                                    hd0 = string3;
                                }
                            }
                            if (ed1 != null) {
                                String str8 = ed1.g;
                                if (str8 == null) {
                                    str8 = ed0.g;
                                }
                                ed0A = ED0.a(ed1, null, null, true, ed0.d, ed0.e, null, str8, 0L, 0L, null, 931);
                            } else {
                                ed0A = ED0.a(ed0, str6, str6, false, null, null, hd0, null, jElapsedRealtime, jElapsedRealtime + 120000, null, 604);
                            }
                            linkedHashMap.put(str6, ed0A);
                        }
                        if (c5730lH1.V.remove(str5)) {
                            ((C5766lQ1) this.T).O = obj2;
                        }
                    } else {
                        c5730lH1.y.b(str5, "no_invite_id");
                    }
                } else if (sf1 instanceof OF1) {
                    C0440Ef1 c0440Ef2 = c5730lH1.y;
                    OF1 of1 = (OF1) sf1;
                    String str9 = "old_app";
                    if (!AbstractC2894ag3.b(of1.c, "old_app") && !AbstractC2894ag3.b(of1.b, "old_app")) {
                        str9 = of1.a;
                    }
                    c0440Ef2.b(str5, str9);
                } else if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    c5730lH1.y.b(str5, "offline");
                } else if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    c5730lH1.y.b(str5, "timeout");
                } else if (sf1 instanceof RF1) {
                    c5730lH1.y.b(str5, ((RF1) sf1).a);
                }
                c5730lH1.V.remove(str5);
                c5730lH1.C();
                return UG2.a;
            case 6:
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
                EnumC4274fq2 enumC4274fq2 = (EnumC4274fq2) this.Q;
                interfaceC6123mk2.setValue(enumC4274fq2);
                SharedPreferences sharedPreferencesR = C4309fz1.a.r((Context) this.R);
                if (sharedPreferencesR != null && (editorEdit = sharedPreferencesR.edit()) != null && (editorPutString = editorEdit.putString("swipe_length", enumC4274fq2.O)) != null) {
                    editorPutString.apply();
                }
                ((InterfaceC6123mk1) this.T).setValue(null);
                return UG2.a;
            case 7:
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.R;
                ((S72) this.Q).G((String) interfaceC6123mk3.getValue());
                ((InterfaceC6123mk1) this.S).setValue(Boolean.TRUE);
                if (!AbstractC8011tn2.o((String) interfaceC6123mk3.getValue())) {
                    ((InterfaceC6123mk1) this.T).setValue(AbstractC5868ln2.q0(4, (String) interfaceC6123mk3.getValue()));
                    GD0 gd0 = MayaForegroundService.T5;
                    GD0.j();
                }
                return UG2.a;
            case 8:
                Boolean bool = Boolean.TRUE;
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.R;
                interfaceC6123mk4.setValue(bool);
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) this.S;
                interfaceC6123mk5.setValue(null);
                AbstractC5030if3.f((WU) this.Q, null, 0, new H82((InterfaceC6123mk1) this.T, interfaceC6123mk5, interfaceC6123mk4, null), 3);
                return UG2.a;
            case 9:
                C0950Jd c0950JdA = ((U9) ((InterfaceC6268nI) this.Q)).a();
                if (c0950JdA != null && (str = c0950JdA.O) != null) {
                    string3 = AbstractC5868ln2.s0(str).toString();
                }
                str2 = string3 != null ? string3 : "";
                C3639dU c3639dU = AbstractC1698Qi0.a;
                AbstractC1698Qi0.b((Context) this.R, AbstractC6079mb1.e("KEYGUIDE pasted via=button shape=", Dg3.m(str2), " from=wizard"));
                int length = str2.length();
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) this.T;
                if (length == 0) {
                    interfaceC6123mk6.setValue(Boolean.TRUE);
                } else {
                    interfaceC6123mk6.setValue(Boolean.FALSE);
                    ((C7328rF0) this.S).a.setValue(str2);
                }
                return UG2.a;
            case 10:
                if (((AtomicBoolean) this.Q).compareAndSet(false, true)) {
                    C2544Yl2 c2544Yl4 = C9106xt1.a;
                    EnumC9642zt1 enumC9642zt1 = EnumC9642zt1.P;
                    Context context2 = (Context) this.S;
                    C9106xt1.a(context2, enumC9642zt1, 0, null, 12);
                    AbstractC5030if3.f((WU) this.T, null, 0, new C5162j92((C1591Ph1) ((InterfaceC0035Ai0) this.R), context2, null), 3);
                }
                return UG2.a;
            case 11:
                C8322uy1 c8322uy1 = (C8322uy1) this.T;
                if (c8322uy1.h() < AbstractC6820pM.f((List) this.Q)) {
                    AbstractC6494o8.o(1, c8322uy1);
                } else {
                    try {
                        ((Context) this.S).getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("setup_done", true).apply();
                        break;
                    } catch (Throwable unused2) {
                    }
                    ((InterfaceC0035Ai0) this.R).a();
                }
                return UG2.a;
            case 12:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                ((InterfaceC6123mk1) this.T).setValue(null);
                C2544Yl2 c2544Yl5 = C0217Cb2.b;
                C8491vb2 c8491vb2 = C8491vb2.a;
                C3064bK c3064bK = (C3064bK) this.R;
                String str10 = c3064bK.b;
                String str11 = (String) this.S;
                boolean zH = c2544Yl5.h(c8491vb2, new C8759wb2(str10, str11));
                Context context3 = (Context) this.Q;
                if (zH) {
                    AbstractC5030if3.f(C0217Cb2.c, null, 0, new C9295yb2(c3064bK, null, context3.getApplicationContext(), str11), 3);
                } else if (((InterfaceC9027xb2) c2544Yl5.getValue()) instanceof C8223ub2) {
                    c2544Yl5.j(null, new C8759wb2(str10, str11));
                    AbstractC5030if3.f(C0217Cb2.c, null, 0, new C9295yb2(c3064bK, null, context3.getApplicationContext(), str11), 3);
                } else {
                    AbstractC1984Tb2.g(context3, AbstractC8765wc3.h(context3, R.string.toolsui_sites_another_publish, new Object[0]));
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                ((C1488Oh2) this.Q).getClass();
                AccessibilityNodeInfo accessibilityNodeInfoD = C1488Oh2.d((MayaAccessibilityService) this.R, (String) this.S);
                if (accessibilityNodeInfoD == null) {
                    return null;
                }
                try {
                    accessibilityNodeInfoD.refresh();
                    break;
                } catch (Throwable unused3) {
                }
                CharSequence text2 = accessibilityNodeInfoD.getText();
                if (text2 == null || (string = text2.toString()) == null || (string2 = AbstractC5868ln2.s0(string).toString()) == null || !string2.equals(AbstractC5868ln2.s0((String) this.T).toString())) {
                    return Boolean.TRUE;
                }
                return null;
            case TYPE_ENUM_VALUE:
                InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) this.Q;
                C2632Zh2 c2632Zh2D = Y03.d((String) interfaceC6123mk7.getValue());
                if (c2632Zh2D != null) {
                    ((InterfaceC6123mk1) this.T).setValue(c2632Zh2D);
                    ((C2528Yh2) this.R).a.edit().putInt("daily_hour", c2632Zh2D.a).putInt("daily_min", c2632Zh2D.b).apply();
                    interfaceC6123mk7.setValue(c2632Zh2D.a());
                    Z03.j((Context) this.S);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                WU wu = (WU) this.Q;
                AbstractC5030if3.f(wu, null, 0, new C2428Xi2((C6887pc0) this.R, (C5013ic0) this.S, (C3639dU) wu, (C2628Zg2) this.T, null), 3);
                return UG2.a;
            case 16:
                Context context4 = (Context) this.Q;
                Intent intent = new Intent(context4, (Class<?>) TerminalReelActivity.class);
                if (((EnumC4305fy1) ((InterfaceC6123mk1) this.R).getValue()) == EnumC4305fy1.Q) {
                    intent.putExtra("terminal_record", ((C8590vy1) this.S).h());
                    intent.putExtra("terminal_speed", ((C8322uy1) this.T).h());
                }
                context4.startActivity(intent);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                final InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) this.S;
                FG2 fg2 = (FG2) interfaceC6123mk8.getValue();
                FG2 fg3 = (FG2) this.Q;
                boolean z2 = fg2 == fg3;
                final ?? r6 = (MediaPlayer[]) this.R;
                AbstractC9301yc3.c(r6, interfaceC6123mk8);
                Boolean bool2 = Boolean.FALSE;
                InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) this.T;
                interfaceC6123mk9.setValue(bool2);
                UG2 ug2 = UG2.a;
                if (!z2) {
                    interfaceC6123mk8.setValue(fg3);
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    r6[0] = mediaPlayer;
                    try {
                        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build());
                        mediaPlayer.setDataSource(fg3.Q);
                        mediaPlayer.setOnPreparedListener(new GG2());
                        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: HG2
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mediaPlayer2) {
                                AbstractC9301yc3.c(r6, interfaceC6123mk8);
                            }
                        });
                        mediaPlayer.setOnErrorListener(new C9299yc1(i, r6, interfaceC6123mk8, interfaceC6123mk9));
                        mediaPlayer.prepareAsync();
                        nu1 = ug2;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (OU1.a(nu1) != null) {
                        AbstractC9301yc3.c(r6, interfaceC6123mk8);
                        interfaceC6123mk9.setValue(Boolean.TRUE);
                    }
                }
                return ug2;
            case TYPE_SINT64_VALUE:
                C8682wI2 c8682wI2 = (C8682wI2) this.Q;
                boolean zCanRequestPackageInstalls = c8682wI2.a.getPackageManager().canRequestPackageInstalls();
                Context context5 = c8682wI2.a;
                c8682wI2.g("tapped via=" + ((String) this.R) + " canInstall=" + (zCanRequestPackageInstalls ? "yes" : "no"));
                UG2 ug3 = UG2.a;
                Context context6 = (Context) this.S;
                if (zCanRequestPackageInstalls) {
                    c8682wI2.e(context6);
                } else {
                    BU0 bu0 = (BU0) this.T;
                    try {
                        bu0.f(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context5.getPackageName())));
                        nu2 = ug3;
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    Throwable thA = OU1.a(nu2);
                    if (thA != null) {
                        c8682wI2.g("install-apps page did not open for a result: ".concat(thA.getClass().getSimpleName()));
                        try {
                            context6.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context5.getPackageName())).addFlags(268435456));
                            break;
                        } catch (Throwable unused4) {
                        }
                    }
                }
                return ug3;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) this.R;
                if (!((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                    interfaceC6123mk10.setValue(Boolean.TRUE);
                    AbstractC5030if3.f((WU) this.Q, null, 0, new BI2((C8682wI2) this.S, (InterfaceC6123mk1) this.T, interfaceC6123mk10, null), 3);
                }
                return UG2.a;
            case 20:
                ((InterfaceC6123mk1) this.R).setValue("");
                C7866tF2 c7866tF2 = (C7866tF2) this.Q;
                ((InterfaceC6123mk1) this.S).setValue(new C5911ly1(c7866tF2.O, c7866tF2.P));
                Bf3.k((InterfaceC6123mk1) this.T, true);
                return UG2.a;
            case 21:
                String str12 = (String) this.Q;
                boolean zB = AbstractC2894ag3.b(str12, "everyone");
                InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) this.T;
                if (zB) {
                    C9238yN2 c9238yN2 = C9238yN2.a;
                    C9238yN2.l0(str12);
                    ((InterfaceC6123mk1) this.S).setValue(str12);
                    interfaceC6123mk11.setValue("");
                } else {
                    C9238yN2 c9238yN3 = C9238yN2.a;
                    if (C9238yN2.y()) {
                        C9238yN2 c9238yN4 = C9238yN2.a;
                        C9238yN2.l0(str12);
                        ((InterfaceC6123mk1) this.S).setValue(str12);
                        interfaceC6123mk11.setValue("");
                    } else {
                        interfaceC6123mk11.setValue(((CG2) this.R).a(new Object[0], R.string.settings_voice_guardian_enroll_owner_first));
                    }
                }
                return UG2.a;
            case 22:
                if (AbstractC2894ag3.b((String) ((InterfaceC6123mk1) this.S).getValue(), ((YO2) this.Q).a)) {
                    ((C4961iP2) this.R).d();
                    ((InterfaceC6123mk1) this.S).setValue(null);
                } else {
                    ((InterfaceC6123mk1) this.S).setValue(((YO2) this.Q).a);
                    C4961iP2 c4961iP2 = (C4961iP2) this.R;
                    EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) ((InterfaceC6123mk1) this.T).getValue();
                    String str13 = ((YO2) this.Q).a;
                    C5372jx2 c5372jx2 = new C5372jx2((InterfaceC6123mk1) this.S, 13);
                    c4961iP2.d();
                    c4961iP2.f++;
                    Thread thread = new Thread(new XK2(c4961iP2, BM2.b(enumC4104fC1, str13), (C6547oK2) (enumC4104fC1 == EnumC4104fC1.VENOM ? new C6547oK2() : null), c4961iP2.f, c5372jx2), "maya-voice-preview");
                    thread.start();
                    c4961iP2.d = thread;
                }
                return UG2.a;
            case 23:
                Context context7 = (Context) this.S;
                CL1 cl1 = (CL1) this.R;
                AbstractC5030if3.f((WU) this.Q, null, 0, new C6331nX2(context7, cl1, null), 3);
                List list3 = GL1.a;
                InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) this.T;
                interfaceC6123mk12.setValue(new BL1(PU0.h(cl1.a, ((BL1) interfaceC6123mk12.getValue()).a)));
                return UG2.a;
            default:
                Context context8 = (Context) this.T;
                C2837aU0 c2837aU0 = (C2837aU0) this.S;
                AbstractC5030if3.f((WU) this.Q, null, 0, new C6867pX2(context8, c2837aU0, null), 3);
                ((C2628Zg2) this.R).remove(c2837aU0);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1591Ph1(List list, Context context, C5806la1 c5806la1, C8322uy1 c8322uy1) {
        super(0);
        this.P = 11;
        this.Q = list;
        this.S = context;
        this.R = c5806la1;
        this.T = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1591Ph1(AtomicBoolean atomicBoolean, Context context, C3639dU c3639dU, C1591Ph1 c1591Ph1) {
        super(0);
        this.P = 10;
        this.Q = atomicBoolean;
        this.S = context;
        this.T = c3639dU;
        this.R = c1591Ph1;
    }
}
