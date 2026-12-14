package com.getmaya.android.social;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.ui.UnlockActivity;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC3518d13;
import defpackage.AbstractC3672db3;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC4510gi3;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5370jx0;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC5842lh2;
import defpackage.AbstractC5868ln2;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC6651oi2;
import defpackage.AbstractC7896tN0;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8746wY2;
import defpackage.AbstractC8765wc3;
import defpackage.C0684Go1;
import defpackage.C0892Io1;
import defpackage.C2296Wb2;
import defpackage.C2424Xh2;
import defpackage.C2528Yh2;
import defpackage.C2903ai2;
import defpackage.C3639dU;
import defpackage.C3775e;
import defpackage.C3973ei2;
import defpackage.C4309fz1;
import defpackage.C5102ix0;
import defpackage.C5731lH2;
import defpackage.C5910ly0;
import defpackage.C6110mh2;
import defpackage.C6115mi2;
import defpackage.C6174mx0;
import defpackage.C6378nh2;
import defpackage.C6446ny0;
import defpackage.C6646oh2;
import defpackage.C7191qj1;
import defpackage.C7717sh2;
import defpackage.C7985th2;
import defpackage.C8253uh2;
import defpackage.C9062xi2;
import defpackage.DQ1;
import defpackage.EnumC2778aF1;
import defpackage.EnumC5574kh2;
import defpackage.F63;
import defpackage.GD0;
import defpackage.Gg3;
import defpackage.InterfaceC4174fU;
import defpackage.LQ1;
import defpackage.NU1;
import defpackage.PU1;
import defpackage.S72;
import defpackage.UG2;
import defpackage.XU;
import defpackage.Z03;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/social/SocialAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "kh2", "app_release"}, k = 1, mv = {1, 9, 0})
public final class SocialAlarmReceiver extends BroadcastReceiver {
    public static final C3639dU a = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    /* JADX WARN: Code duplicated, block: B:46:0x0161  */
    /* JADX WARN: Code duplicated, block: B:47:0x0178  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public static final Object a(SocialAlarmReceiver socialAlarmReceiver, Context context, C2528Yh2 c2528Yh2, Uri uri, int i, String str, String str2, String str3, int i2, InterfaceC4174fU interfaceC4174fU) {
        C6378nh2 c6378nh2;
        Object nu1;
        Uri uri2;
        C3973ei2 c3973ei2;
        int i3;
        Object obj;
        SocialAlarmReceiver socialAlarmReceiver2;
        Context context2;
        String str4;
        String str5;
        Context context3;
        SocialAlarmReceiver socialAlarmReceiver3;
        AbstractC6651oi2 abstractC6651oi2;
        String str6 = str2;
        socialAlarmReceiver.getClass();
        if (interfaceC4174fU instanceof C6378nh2) {
            c6378nh2 = (C6378nh2) interfaceC4174fU;
            int i4 = c6378nh2.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c6378nh2.b0 = i4 - Integer.MIN_VALUE;
            } else {
                c6378nh2 = new C6378nh2(socialAlarmReceiver, interfaceC4174fU);
            }
        } else {
            c6378nh2 = new C6378nh2(socialAlarmReceiver, interfaceC4174fU);
        }
        Object objE = c6378nh2.Z;
        XU xu = XU.O;
        int i5 = c6378nh2.b0;
        UG2 ug2 = UG2.a;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = c6378nh2.Y;
                c3973ei2 = c6378nh2.X;
                str4 = c6378nh2.W;
                str6 = (String) c6378nh2.V;
                str5 = c6378nh2.U;
                Uri uri3 = (Uri) c6378nh2.T;
                context2 = c6378nh2.S;
                socialAlarmReceiver2 = c6378nh2.R;
                Gg3.i(objE);
                uri2 = uri3;
                obj = objE;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c6378nh2.Y;
                c3973ei2 = (C3973ei2) c6378nh2.V;
                str4 = c6378nh2.U;
                str6 = (String) c6378nh2.T;
                context3 = c6378nh2.S;
                socialAlarmReceiver3 = c6378nh2.R;
                Gg3.i(objE);
            }
            abstractC6651oi2 = (AbstractC6651oi2) objE;
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("SOCIAL auto-post ", c3973ei2.a(), " -> ", DQ1.a(abstractC6651oi2.getClass()).b());
            if (abstractC6651oi2 instanceof C6115mi2) {
                String strH = AbstractC8765wc3.h(context3, R.string.system_social_posted, c3973ei2.a());
                socialAlarmReceiver3.getClass();
                f(i3, context3, strH, str4);
            } else {
                String strH2 = AbstractC8765wc3.h(context3, R.string.system_social_not_posted, str4);
                socialAlarmReceiver3.getClass();
                f(i3, context3, str6, strH2);
            }
            return ug2;
        }
        Gg3.i(objE);
        if (c2528Yh2.a.getBoolean("daily_auto", false)) {
            try {
                String string = c2528Yh2.a.getString("default_platform", "INSTAGRAM");
                if (string == null) {
                    string = "";
                }
                nu1 = EnumC2778aF1.valueOf(string);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = EnumC2778aF1.R;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            List list = C3973ei2.j;
            C3973ei2 c3973ei2D = AbstractC3518d13.d((EnumC2778aF1) nu1, i);
            c6378nh2.R = socialAlarmReceiver;
            c6378nh2.S = context;
            uri2 = uri;
            c6378nh2.T = uri2;
            c6378nh2.U = str;
            c6378nh2.V = str6;
            c6378nh2.W = str3;
            c6378nh2.X = c3973ei2D;
            c6378nh2.Y = i2;
            c6378nh2.b0 = 1;
            Enum enumD = socialAlarmReceiver.d(context, c6378nh2);
            if (enumD == xu) {
                return xu;
            }
            c3973ei2 = c3973ei2D;
            i3 = i2;
            obj = enumD;
            socialAlarmReceiver2 = socialAlarmReceiver;
            context2 = context;
            str4 = str3;
            str5 = str;
        } else {
            f(i2, context, str6, str3);
        }
        return ug2;
        EnumC5574kh2 enumC5574kh2 = (EnumC5574kh2) obj;
        if ((enumC5574kh2 == null ? -1 : AbstractC5842lh2.a[enumC5574kh2.ordinal()]) != -1) {
            File file2 = AbstractC3806e6.a;
            PU1.f("SOCIAL auto-post blocked: ", enumC5574kh2.O);
            String strH3 = AbstractC8765wc3.h(context2, R.string.system_social_post_it_yourself, str4, AbstractC8765wc3.h(context2, enumC5574kh2.P, new Object[0]));
            socialAlarmReceiver2.getClass();
            f(i3, context2, str6, strH3);
        } else {
            C9062xi2 c9062xi2 = new C9062xi2(context2);
            c6378nh2.R = socialAlarmReceiver2;
            c6378nh2.S = context2;
            c6378nh2.T = str6;
            c6378nh2.U = str4;
            c6378nh2.V = c3973ei2;
            c6378nh2.W = null;
            c6378nh2.X = null;
            c6378nh2.Y = i3;
            c6378nh2.b0 = 2;
            objE = C9062xi2.e(c9062xi2, uri2, c3973ei2, str5, c6378nh2, 8);
            if (objE == xu) {
                return xu;
            }
            context3 = context2;
            socialAlarmReceiver3 = socialAlarmReceiver2;
            abstractC6651oi2 = (AbstractC6651oi2) objE;
            File file3 = AbstractC3806e6.a;
            AbstractC7896tN0.l("SOCIAL auto-post ", c3973ei2.a(), " -> ", DQ1.a(abstractC6651oi2.getClass()).b());
            if (abstractC6651oi2 instanceof C6115mi2) {
                String strH4 = AbstractC8765wc3.h(context3, R.string.system_social_posted, c3973ei2.a());
                socialAlarmReceiver3.getClass();
                f(i3, context3, strH4, str4);
            } else {
                String strH5 = AbstractC8765wc3.h(context3, R.string.system_social_not_posted, str4);
                socialAlarmReceiver3.getClass();
                f(i3, context3, str6, strH5);
            }
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x0121  */
    /* JADX WARN: Code duplicated, block: B:49:0x013b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:53:0x0167  */
    /* JADX WARN: Code duplicated, block: B:56:0x0171  */
    /* JADX WARN: Code duplicated, block: B:57:0x0190  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public static final Object b(SocialAlarmReceiver socialAlarmReceiver, Context context, C2528Yh2 c2528Yh2, C2424Xh2 c2424Xh2, InterfaceC4174fU interfaceC4174fU) {
        C8253uh2 c8253uh2;
        C2528Yh2 c2528Yh3;
        Uri uri;
        String str;
        EnumC2778aF1 enumC2778aF1;
        String lowerCase;
        int i;
        C3973ei2 c3973ei2D;
        String strH;
        Object objD;
        SocialAlarmReceiver socialAlarmReceiver2;
        Context context2;
        C3973ei2 c3973ei2;
        String str2;
        Uri uri2;
        EnumC5574kh2 enumC5574kh2;
        Context context3;
        SocialAlarmReceiver socialAlarmReceiver3;
        AbstractC6651oi2 abstractC6651oi2;
        SocialAlarmReceiver socialAlarmReceiver4 = socialAlarmReceiver;
        Context context4 = context;
        C2424Xh2 c2424Xh3 = c2424Xh2;
        socialAlarmReceiver.getClass();
        if (interfaceC4174fU instanceof C8253uh2) {
            c8253uh2 = (C8253uh2) interfaceC4174fU;
            int i2 = c8253uh2.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8253uh2.Z = i2 - Integer.MIN_VALUE;
            } else {
                c8253uh2 = new C8253uh2(socialAlarmReceiver4, interfaceC4174fU);
            }
        } else {
            c8253uh2 = new C8253uh2(socialAlarmReceiver4, interfaceC4174fU);
        }
        C8253uh2 c8253uh3 = c8253uh2;
        Object objE = c8253uh3.X;
        Object obj = XU.O;
        int i3 = c8253uh3.Z;
        UG2 ug2 = UG2.a;
        if (i3 != 0) {
            if (i3 == 1) {
                C2424Xh2 c2424Xh4 = (C2424Xh2) c8253uh3.U;
                C2528Yh2 c2528Yh4 = (C2528Yh2) c8253uh3.T;
                Context context5 = c8253uh3.S;
                SocialAlarmReceiver socialAlarmReceiver5 = c8253uh3.R;
                Gg3.i(objE);
                c2424Xh3 = c2424Xh4;
                socialAlarmReceiver4 = socialAlarmReceiver5;
                c2528Yh3 = c2528Yh4;
                context4 = context5;
            } else {
                if (i3 == 2) {
                    str2 = c8253uh3.W;
                    c3973ei2 = (C3973ei2) c8253uh3.V;
                    Uri uri3 = (Uri) c8253uh3.U;
                    C2424Xh2 c2424Xh5 = (C2424Xh2) c8253uh3.T;
                    Context context6 = c8253uh3.S;
                    SocialAlarmReceiver socialAlarmReceiver6 = c8253uh3.R;
                    Gg3.i(objE);
                    context2 = context6;
                    socialAlarmReceiver2 = socialAlarmReceiver6;
                    uri2 = uri3;
                    c2424Xh3 = c2424Xh5;
                    enumC5574kh2 = (EnumC5574kh2) objE;
                    if (enumC5574kh2 != null) {
                        String strH2 = AbstractC8765wc3.h(context2, R.string.system_social_scheduled_blocked, c3973ei2.a(), AbstractC8765wc3.h(context2, enumC5574kh2.P, new Object[0]));
                        socialAlarmReceiver2.getClass();
                        f(90202, context2, str2, strH2);
                    } else {
                        C9062xi2 c9062xi2 = new C9062xi2(context2);
                        String str3 = c2424Xh3.g;
                        c8253uh3.R = socialAlarmReceiver2;
                        c8253uh3.S = context2;
                        c8253uh3.T = c2424Xh3;
                        c8253uh3.U = c3973ei2;
                        c8253uh3.V = str2;
                        c8253uh3.W = null;
                        c8253uh3.Z = 3;
                        objE = C9062xi2.e(c9062xi2, uri2, c3973ei2, str3, c8253uh3, 8);
                        if (objE == obj) {
                            return obj;
                        }
                        context3 = context2;
                        socialAlarmReceiver3 = socialAlarmReceiver2;
                    }
                    return ug2;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c8253uh3.V;
                c3973ei2 = (C3973ei2) c8253uh3.U;
                c2424Xh3 = (C2424Xh2) c8253uh3.T;
                context3 = c8253uh3.S;
                socialAlarmReceiver3 = c8253uh3.R;
                Gg3.i(objE);
            }
            abstractC6651oi2 = (AbstractC6651oi2) objE;
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("SOCIAL scheduled ", c3973ei2.a(), " -> ", DQ1.a(abstractC6651oi2.getClass()).b());
            if (abstractC6651oi2 instanceof C6115mi2) {
                String strH3 = AbstractC8765wc3.h(context3, R.string.system_social_posted, c3973ei2.a());
                String strP0 = AbstractC5868ln2.p0(80, c2424Xh3.g);
                socialAlarmReceiver3.getClass();
                f(90202, context3, strH3, strP0);
            } else {
                String strH4 = AbstractC8765wc3.h(context3, R.string.system_social_not_posted, c3973ei2.a());
                socialAlarmReceiver3.getClass();
                f(90202, context3, str2, strH4);
            }
            return ug2;
        }
        Gg3.i(objE);
        if (!AbstractC8011tn2.o(c2424Xh3.e)) {
            uri = Uri.parse(c2424Xh3.e);
            c2528Yh3 = c2528Yh2;
        } else {
            String str4 = c2424Xh3.f;
            if (!AbstractC8011tn2.o(str4)) {
                c8253uh3.R = socialAlarmReceiver4;
                c8253uh3.S = context4;
                c2528Yh3 = c2528Yh2;
                c8253uh3.T = c2528Yh3;
                c8253uh3.U = c2424Xh3;
                c8253uh3.Z = 1;
                objE = socialAlarmReceiver4.e(c8253uh3, context4, str4);
                if (objE == obj) {
                    return obj;
                }
            } else {
                c2528Yh3 = c2528Yh2;
                uri = null;
            }
        }
        if (uri == null) {
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.t(c2424Xh3.a, "SOCIAL queued post ", ": no image");
        } else {
            C6446ny0 c6446ny0 = C6446ny0.a;
            String string = uri.toString();
            str = c2424Xh3.f;
            if (AbstractC8011tn2.o(str)) {
                str = "scheduled post";
            }
            c6446ny0.b(string, str, C5910ly0.b);
            EnumC2778aF1.Q.getClass();
            enumC2778aF1 = (EnumC2778aF1) AbstractC6552oM.K(GD0.t(c2424Xh3.c));
            if (enumC2778aF1 == null) {
                enumC2778aF1 = EnumC2778aF1.R;
            }
            lowerCase = c2424Xh3.d.toLowerCase(Locale.ROOT);
            if (!AbstractC5868ln2.x(lowerCase, "story", false) || AbstractC5868ln2.x(lowerCase, "stories", false) || AbstractC5868ln2.x(lowerCase, "status", false)) {
                i = 1;
            } else {
                i = 2;
            }
            List list = C3973ei2.j;
            c3973ei2D = AbstractC3518d13.d(enumC2778aF1, i);
            strH = AbstractC8765wc3.h(context4, R.string.system_social_scheduled_ready, new Object[0]);
            if (c2528Yh3.a.getBoolean("daily_auto", false)) {
                c8253uh3.R = socialAlarmReceiver4;
                c8253uh3.S = context4;
                c8253uh3.T = c2424Xh3;
                c8253uh3.U = uri;
                c8253uh3.V = c3973ei2D;
                c8253uh3.W = strH;
                c8253uh3.Z = 2;
                objD = socialAlarmReceiver4.d(context4, c8253uh3);
                if (objD == obj) {
                    return obj;
                }
                socialAlarmReceiver2 = socialAlarmReceiver4;
                context2 = context4;
                c3973ei2 = c3973ei2D;
                str2 = strH;
                uri2 = uri;
                objE = objD;
                enumC5574kh2 = (EnumC5574kh2) objE;
                if (enumC5574kh2 != null) {
                    String strH5 = AbstractC8765wc3.h(context2, R.string.system_social_scheduled_blocked, c3973ei2.a(), AbstractC8765wc3.h(context2, enumC5574kh2.P, new Object[0]));
                    socialAlarmReceiver2.getClass();
                    f(90202, context2, str2, strH5);
                } else {
                    C9062xi2 c9062xi3 = new C9062xi2(context2);
                    String str5 = c2424Xh3.g;
                    c8253uh3.R = socialAlarmReceiver2;
                    c8253uh3.S = context2;
                    c8253uh3.T = c2424Xh3;
                    c8253uh3.U = c3973ei2;
                    c8253uh3.V = str2;
                    c8253uh3.W = null;
                    c8253uh3.Z = 3;
                    objE = C9062xi2.e(c9062xi3, uri2, c3973ei2, str5, c8253uh3, 8);
                    if (objE == obj) {
                        return obj;
                    }
                    context3 = context2;
                    socialAlarmReceiver3 = socialAlarmReceiver2;
                    abstractC6651oi2 = (AbstractC6651oi2) objE;
                    File file3 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("SOCIAL scheduled ", c3973ei2.a(), " -> ", DQ1.a(abstractC6651oi2.getClass()).b());
                    if (abstractC6651oi2 instanceof C6115mi2) {
                        String strH6 = AbstractC8765wc3.h(context3, R.string.system_social_posted, c3973ei2.a());
                        String strP1 = AbstractC5868ln2.p0(80, c2424Xh3.g);
                        socialAlarmReceiver3.getClass();
                        f(90202, context3, strH6, strP1);
                    } else {
                        String strH7 = AbstractC8765wc3.h(context3, R.string.system_social_not_posted, c3973ei2.a());
                        socialAlarmReceiver3.getClass();
                        f(90202, context3, str2, strH7);
                    }
                }
            } else {
                String strH8 = AbstractC8765wc3.h(context4, R.string.system_social_scheduled_open, c3973ei2D.a());
                socialAlarmReceiver4.getClass();
                f(90202, context4, strH, strH8);
            }
        }
        return ug2;
        uri = (Uri) objE;
        if (uri == null) {
            File file4 = AbstractC3806e6.a;
            AbstractC0094Ax.t(c2424Xh3.a, "SOCIAL queued post ", ": no image");
        } else {
            C6446ny0 c6446ny1 = C6446ny0.a;
            String string2 = uri.toString();
            str = c2424Xh3.f;
            if (AbstractC8011tn2.o(str)) {
                str = "scheduled post";
            }
            c6446ny1.b(string2, str, C5910ly0.b);
            EnumC2778aF1.Q.getClass();
            enumC2778aF1 = (EnumC2778aF1) AbstractC6552oM.K(GD0.t(c2424Xh3.c));
            if (enumC2778aF1 == null) {
                enumC2778aF1 = EnumC2778aF1.R;
            }
            lowerCase = c2424Xh3.d.toLowerCase(Locale.ROOT);
            if (AbstractC5868ln2.x(lowerCase, "story", false)) {
                i = 1;
            } else {
                i = 1;
            }
            List list2 = C3973ei2.j;
            c3973ei2D = AbstractC3518d13.d(enumC2778aF1, i);
            strH = AbstractC8765wc3.h(context4, R.string.system_social_scheduled_ready, new Object[0]);
            if (c2528Yh3.a.getBoolean("daily_auto", false)) {
                String strH9 = AbstractC8765wc3.h(context4, R.string.system_social_scheduled_open, c3973ei2D.a());
                socialAlarmReceiver4.getClass();
                f(90202, context4, strH, strH9);
            } else {
                c8253uh3.R = socialAlarmReceiver4;
                c8253uh3.S = context4;
                c8253uh3.T = c2424Xh3;
                c8253uh3.U = uri;
                c8253uh3.V = c3973ei2D;
                c8253uh3.W = strH;
                c8253uh3.Z = 2;
                objD = socialAlarmReceiver4.d(context4, c8253uh3);
                if (objD == obj) {
                    return obj;
                }
                socialAlarmReceiver2 = socialAlarmReceiver4;
                context2 = context4;
                c3973ei2 = c3973ei2D;
                str2 = strH;
                uri2 = uri;
                objE = objD;
                enumC5574kh2 = (EnumC5574kh2) objE;
                if (enumC5574kh2 != null) {
                    String strH10 = AbstractC8765wc3.h(context2, R.string.system_social_scheduled_blocked, c3973ei2.a(), AbstractC8765wc3.h(context2, enumC5574kh2.P, new Object[0]));
                    socialAlarmReceiver2.getClass();
                    f(90202, context2, str2, strH10);
                } else {
                    C9062xi2 c9062xi4 = new C9062xi2(context2);
                    String str6 = c2424Xh3.g;
                    c8253uh3.R = socialAlarmReceiver2;
                    c8253uh3.S = context2;
                    c8253uh3.T = c2424Xh3;
                    c8253uh3.U = c3973ei2;
                    c8253uh3.V = str2;
                    c8253uh3.W = null;
                    c8253uh3.Z = 3;
                    objE = C9062xi2.e(c9062xi4, uri2, c3973ei2, str6, c8253uh3, 8);
                    if (objE == obj) {
                        return obj;
                    }
                    context3 = context2;
                    socialAlarmReceiver3 = socialAlarmReceiver2;
                    abstractC6651oi2 = (AbstractC6651oi2) objE;
                    File file5 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("SOCIAL scheduled ", c3973ei2.a(), " -> ", DQ1.a(abstractC6651oi2.getClass()).b());
                    if (abstractC6651oi2 instanceof C6115mi2) {
                        String strH11 = AbstractC8765wc3.h(context3, R.string.system_social_posted, c3973ei2.a());
                        String strP2 = AbstractC5868ln2.p0(80, c2424Xh3.g);
                        socialAlarmReceiver3.getClass();
                        f(90202, context3, strH11, strP2);
                    } else {
                        String strH12 = AbstractC8765wc3.h(context3, R.string.system_social_not_posted, c3973ei2.a());
                        socialAlarmReceiver3.getClass();
                        f(90202, context3, str2, strH12);
                    }
                }
            }
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:111:0x0301  */
    /* JADX WARN: Code duplicated, block: B:113:0x030b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0315  */
    /* JADX WARN: Code duplicated, block: B:119:0x032d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0337  */
    /* JADX WARN: Code duplicated, block: B:124:0x0347  */
    /* JADX WARN: Code duplicated, block: B:126:0x0350  */
    /* JADX WARN: Code duplicated, block: B:128:0x036c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0375  */
    /* JADX WARN: Code duplicated, block: B:135:0x038c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0394  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x01ee A[EDGE_INSN: B:154:0x01ee->B:71:0x01ee BREAK  A[LOOP:0: B:55:0x01c2->B:156:0x01c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x028b A[EDGE_INSN: B:161:0x028b->B:98:0x028b BREAK  A[LOOP:2: B:82:0x025c->B:166:0x025c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0077  */
    /* JADX WARN: Code duplicated, block: B:170:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d4 A[LOOP:4: B:26:0x00ce->B:28:0x00d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x0111  */
    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
    /* JADX WARN: Code duplicated, block: B:41:0x012c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0138 A[LOOP:6: B:39:0x0126->B:43:0x0138, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x019d  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x0204  */
    /* JADX WARN: Code duplicated, block: B:77:0x021b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x023f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0262  */
    /* JADX WARN: Code duplicated, block: B:86:0x0264  */
    /* JADX WARN: Code duplicated, block: B:89:0x0273 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0286  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x019d -> B:51:0x01aa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(com.getmaya.android.social.SocialAlarmReceiver r27, android.content.Context r28, defpackage.C1696Qh2 r29, defpackage.EnumC3647dW r30, int r31, java.util.List r32, java.util.ArrayList r33, defpackage.InterfaceC4174fU r34) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getmaya.android.social.SocialAlarmReceiver.c(com.getmaya.android.social.SocialAlarmReceiver, android.content.Context, Qh2, dW, int, java.util.List, java.util.ArrayList, fU):java.lang.Object");
    }

    public static void f(int i, Context context, String str, String str2) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_social", AbstractC8765wc3.h(context, R.string.system_channel_social, new Object[0]), 3));
        PendingIntent activity = PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).addFlags(335544320), 201326592);
        C0892Io1 c0892Io1 = new C0892Io1(context, "maya_social");
        c0892Io1.B.icon = android.R.drawable.ic_menu_gallery;
        c0892Io1.e = C0892Io1.c(str);
        c0892Io1.f = C0892Io1.c(str2);
        C0684Go1 c0684Go1 = new C0684Go1();
        c0684Go1.P = C0892Io1.c(str2);
        c0892Io1.e(c0684Go1);
        c0892Io1.d(16, true);
        c0892Io1.g = activity;
        AbstractC3672db3.e(context, c0892Io1, "maya_social");
        notificationManager.notify(i, c0892Io1.b());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum d(Context context, InterfaceC4174fU interfaceC4174fU) {
        C6110mh2 c6110mh2;
        if (interfaceC4174fU instanceof C6110mh2) {
            c6110mh2 = (C6110mh2) interfaceC4174fU;
            int i = c6110mh2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6110mh2.U = i - Integer.MIN_VALUE;
            } else {
                c6110mh2 = new C6110mh2(this, interfaceC4174fU);
            }
        } else {
            c6110mh2 = new C6110mh2(this, interfaceC4174fU);
        }
        Object objA = c6110mh2.S;
        XU xu = XU.O;
        int i2 = c6110mh2.U;
        if (i2 != 0) {
            if (i2 == 1) {
                context = c6110mh2.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
            if (((Boolean) objA).booleanValue()) {
                return null;
            }
            return EnumC5574kh2.S;
        }
        Gg3.i(objA);
        C3775e c3775e = C3775e.a;
        c6110mh2.R = context;
        c6110mh2.U = 1;
        objA = C3775e.a.a(2500L, c6110mh2);
        if (objA == xu) {
            return xu;
        }
        if (objA == null) {
            return EnumC5574kh2.Q;
        }
        if (AbstractC4510gi3.j(context)) {
            return null;
        }
        if (AbstractC4510gi3.n(context) && !C4309fz1.a.b(context)) {
            return EnumC5574kh2.R;
        }
        C5731lH2 c5731lH2 = UnlockActivity.P;
        c6110mh2.R = null;
        c6110mh2.U = 2;
        objA = UnlockActivity.P.e(context, true, null, c6110mh2);
        if (objA == xu) {
            return xu;
        }
        if (((Boolean) objA).booleanValue()) {
            return null;
        }
        return EnumC5574kh2.S;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Comparable e(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        C6646oh2 c6646oh2;
        String strO;
        if (interfaceC4174fU instanceof C6646oh2) {
            c6646oh2 = (C6646oh2) interfaceC4174fU;
            int i = c6646oh2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6646oh2.V = i - Integer.MIN_VALUE;
            } else {
                c6646oh2 = new C6646oh2(this, interfaceC4174fU);
            }
        } else {
            c6646oh2 = new C6646oh2(this, interfaceC4174fU);
        }
        Object objI = c6646oh2.T;
        XU xu = XU.O;
        int i2 = c6646oh2.V;
        if (i2 == 0) {
            Gg3.i(objI);
            S72 s72D = S72.g.d(context);
            C6174mx0 c6174mx0 = new C6174mx0(context, s72D.i(), s72D.f());
            C2296Wb2 c2296Wb2 = C5910ly0.b;
            c6646oh2.R = context;
            c6646oh2.S = str;
            c6646oh2.V = 1;
            objI = C6174mx0.i(c6174mx0, str, c2296Wb2, c6646oh2);
            if (objI == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c6646oh2.S;
            context = c6646oh2.R;
            Gg3.i(objI);
        }
        AbstractC5370jx0 abstractC5370jx0 = (AbstractC5370jx0) objI;
        if ((abstractC5370jx0 instanceof C5102ix0) && (strO = C7191qj1.O(context, str, ((C5102ix0) abstractC5370jx0).a, null)) != null && AbstractC8011tn2.u(strO, "content://", false)) {
            return Uri.parse(strO);
        }
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws JSONException {
        Context applicationContext = context.getApplicationContext();
        C2528Yh2 c2528Yh2M = C2528Yh2.b.m(applicationContext);
        Z03.j(applicationContext);
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            C3639dU c3639dU = a;
            if (iHashCode != -1761462317) {
                if (iHashCode == -348674314 && action.equals("com.getmaya.android.social.DAILY_STORY")) {
                    SharedPreferences sharedPreferences = c2528Yh2M.a;
                    if (sharedPreferences.getBoolean("daily_on", false)) {
                        int iA = C2903ai2.a();
                        if (sharedPreferences.getInt("daily_last_day", -1) == iA) {
                            AbstractC3806e6.c("SOCIAL daily already done today");
                            return;
                        } else {
                            sharedPreferences.edit().putInt("daily_last_day", iA).apply();
                            AbstractC5030if3.f(c3639dU, null, 0, new C7717sh2(iA, c2528Yh2M, this, applicationContext, null), 3);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (action.equals("com.getmaya.android.social.QUEUED_POST")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                List listC = c2528Yh2M.c();
                ArrayList<C2424Xh2> arrayList = new ArrayList();
                for (Object obj : listC) {
                    if (((C2424Xh2) obj).b <= jCurrentTimeMillis) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                for (C2424Xh2 c2424Xh2 : arrayList) {
                    c2528Yh2M.d(c2424Xh2.a);
                    LQ1 lq1 = C2903ai2.a;
                    if (jCurrentTimeMillis - c2424Xh2.b > 10800000) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("SOCIAL queued post " + c2424Xh2.a + " dropped as stale");
                    } else {
                        AbstractC5030if3.f(c3639dU, null, 0, new C7985th2(this, applicationContext, c2528Yh2M, c2424Xh2, null), 3);
                    }
                }
                Z03.j(applicationContext);
            }
        }
    }
}
