package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: a01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2708a01 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ S72 P;
    public final /* synthetic */ EnumC4104fC1 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C3454cm1 W;
    public final /* synthetic */ C5398k30 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ Context b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ WM0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2708a01(S72 s72, EnumC4104fC1 enumC4104fC1, C7121qU0 c7121qU0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk3, boolean z, long j, Context context, InterfaceC6123mk1 interfaceC6123mk4, WM0 wm0) {
        super(1);
        this.P = s72;
        this.Q = enumC4104fC1;
        this.R = c7121qU0;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = wu;
        this.V = str;
        this.W = c3454cm1;
        this.X = c5398k30;
        this.Y = interfaceC6123mk3;
        this.Z = z;
        this.a0 = j;
        this.b0 = context;
        this.c0 = interfaceC6123mk4;
        this.d0 = wm0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C2919am1 c2919am1 = (C2919am1) obj;
        boolean z = this.Z;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.R;
        O63.b(c2919am1, "home", new JN(new SZ0(this.P, this.Q, (C7121qU0) interfaceC0035Ai0, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, z), true, 530253127));
        Context context = this.b0;
        long j = this.a0;
        O63.b(c2919am1, "vibes", new JN(new C4378gE(j, context), true, 1892314096));
        O63.b(c2919am1, "yaadein", new JN(new YZ0(this.a0, this.U, this.V, this.W, this.X), true, 2076322447));
        O63.b(c2919am1, "chat", new JN(new ZZ0(0, j), true, -2034636498));
        O63.b(c2919am1, "scanner", new JN(new ZZ0(1, j), true, -1850628147));
        O63.b(c2919am1, "maya_home", PO.g);
        O63.b(c2919am1, "maya_rules", new JN(new ZZ0(2, j), true, -1482611445));
        O63.b(c2919am1, "pc_hub", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 9), true, -1298603094));
        O63.b(c2919am1, "markets", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 10), true, -1114594743));
        O63.b(c2919am1, "marketing", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 11), true, -930586392));
        C3454cm1 c3454cm1 = this.W;
        O63.b(c2919am1, "qr_scan", new JN(new LZ0(c3454cm1, 0), true, 1951017562));
        O63.b(c2919am1, "settings", new JN(new NZ0(this.P, this.U, this.V, this.W, this.X, 0), true, 2135025913));
        O63.b(c2919am1, "settings_search", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 0), true, -1975933032));
        O63.b(c2919am1, "settings_skills", PO.h);
        O63.b(c2919am1, "settings_email", PO.i);
        O63.b(c2919am1, "settings_whatsapp_groups", PO.j);
        O63.b(c2919am1, "settings_personal", new JN(new NZ0(this.P, this.U, this.V, this.W, this.X, 1), true, -1239899628));
        O63.b(c2919am1, "key_setup", new JN(new QZ0(this.P, this.U, this.V, this.W, this.X, (C7121qU0) interfaceC0035Ai0), true, -1055891277));
        O63.b(c2919am1, "settings_maya", new JN(new NZ0(this.P, this.U, this.V, this.W, this.X, 2), true, -871882926));
        S72 s72 = this.P;
        O63.b(c2919am1, "settings_secret", new JN(new RZ0(s72, 0), true, -687874575));
        O63.b(c2919am1, "settings_subagents", new JN(new RZ0(s72, 1), true, -934658149));
        O63.b(c2919am1, "settings_optional", new JN(new RZ0(s72, 2), true, -750649798));
        O63.b(c2919am1, "settings_battery", PO.k);
        O63.b(c2919am1, "settings_voice_engine", new JN(new RZ0(s72, 3), true, -382633096));
        O63.b(c2919am1, "settings_social", PO.l);
        O63.b(c2919am1, "settings_connectors", PO.m);
        O63.b(c2919am1, "settings_backup", PO.n);
        O63.b(c2919am1, "advanced", new JN(new NZ0(this.P, this.U, this.V, this.W, this.X, 3), true, 353400308));
        O63.b(c2919am1, "documents", PO.o);
        O63.b(c2919am1, "my_pictures", PO.p);
        O63.b(c2919am1, "code_projects", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 1), true, 474633436));
        WU wu = this.U;
        String str = this.V;
        C5398k30 c5398k30 = this.X;
        O63.b(c2919am1, "permissions", new JN(new UZ0(wu, str, c3454cm1, c5398k30, 0), true, 658641787));
        O63.b(c2919am1, "terminal", PO.q);
        O63.b(c2919am1, "games", new JN(new UZ0(wu, str, c3454cm1, c5398k30, 1), true, 1026658489));
        O63.b(c2919am1, "play_match/{game}", new JN(new PZ0(this.Z, this.W, this.U, this.V, this.X, 2), true, 1210666840));
        O63.b(c2919am1, "carrom", new JN(new WZ0(this.Z, this.S, this.c0, this.W, this.U, this.V, this.X, 0), true, 1394675191));
        O63.b(c2919am1, "snakes", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 3), true, 1578683542));
        O63.b(c2919am1, "play_friends", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 4), true, 1762691893));
        O63.b(c2919am1, "play_room", new JN(new PZ0(this.Z, this.W, this.U, this.V, this.X, 5), true, 1946700244));
        O63.b(c2919am1, "play_chat/{peer}", new JN(new PZ0(this.Z, this.W, this.U, this.V, this.X, 6), true, 2130708595));
        O63.b(c2919am1, "ludo", new JN(new WZ0(this.Z, this.S, this.c0, this.W, this.U, this.V, this.X, 1), true, 1883925021));
        O63.b(c2919am1, "chess", new JN(new WZ0(this.Z, this.S, this.c0, this.W, this.U, this.V, this.X, 2), true, 2067933372));
        O63.b(c2919am1, "settings_accessibility", PO.r);
        O63.b(c2919am1, "event_triggers", PO.s);
        O63.b(c2919am1, "settings_autoreply", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 7), true, -1675008871));
        O63.b(c2919am1, "settings_screen_lock", new JN(new UZ0(wu, str, c3454cm1, c5398k30, 2), true, -1491000520));
        O63.b(c2919am1, "settings_lock_credentials", PO.t);
        O63.b(c2919am1, "settings_theme", PO.u);
        O63.b(c2919am1, "settings_appearance", new JN(new RZ0(s72, 4), true, -938975467));
        O63.b(c2919am1, "settings_behaviour", new JN(new RZ0(s72, 5), true, -754967116));
        O63.b(c2919am1, "settings_typing", new JN(new RZ0(s72, 6), true, -1001750690));
        O63.b(c2919am1, "settings_guardian", PO.v);
        O63.b(c2919am1, "settings_faces", new JN(new UZ0(wu, str, c3454cm1, c5398k30, 3), true, -633733988));
        O63.b(c2919am1, "settings_face_lock", new JN(new NZ0(this.W, this.U, this.V, this.X, this.b0), true, -449725637));
        O63.b(c2919am1, "settings_face_attempts", PO.w);
        O63.b(c2919am1, "settings_app_lock", new JN(new PZ0(this.Z, this.U, this.V, this.W, this.X, 8), true, -81708935));
        O63.b(c2919am1, "photos_of", PO.x);
        O63.b(c2919am1, "settings_faces_capture", new JN(new LZ0(c3454cm1, 1), true, 286307767));
        O63.b(c2919am1, "selfie_coach", new JN(new LZ0(c3454cm1, 2), true, 470316118));
        O63.b(c2919am1, "settings_sos", new JN(new RZ0(s72, 7), true, 654324469));
        O63.b(c2919am1, "settings_touch_guard", PO.y);
        O63.b(c2919am1, "settings_awareness", new JN(new NZ0(this.P, this.U, this.V, this.W, this.X, 4), true, 591549246));
        O63.b(c2919am1, "about", PO.z);
        O63.b(c2919am1, "privacy", PO.A);
        O63.b(c2919am1, "license", new JN(new C1253Mb(this.d0, 2), true, 1143574299));
        O63.b(c2919am1, "notices", PO.B);
        O63.b(c2919am1, "whiteboard", new JN(new UZ0(wu, c5398k30, c3454cm1, str), true, 1511591001));
        return UG2.a;
    }
}
