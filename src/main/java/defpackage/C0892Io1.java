package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Io1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0892Io1 {
    public final boolean A;
    public final Notification B;
    public boolean C;
    public final ArrayList D;
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public PendingIntent h;
    public IconCompat i;
    public int j;
    public int k;
    public boolean m;
    public P63 n;
    public CharSequence o;
    public int p;
    public int q;
    public boolean r;
    public String t;
    public Bundle u;
    public Notification x;
    public String y;
    public long z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean l = true;
    public boolean s = false;
    public int v = 0;
    public int w = 0;

    public C0892Io1(Context context, String str) {
        Notification notification = new Notification();
        this.B = notification;
        this.a = context;
        this.y = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.k = 0;
        this.D = new ArrayList();
        this.A = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, String str, PendingIntent pendingIntent) {
        this.b.add(new C0268Co1(i == 0 ? null : IconCompat.a(null, "", i), str, pendingIntent, new Bundle(), null, null, true, 0, true, false, false));
    }

    public final Notification b() {
        Bundle bundle;
        Bundle[] bundleArr;
        int i;
        ArrayList arrayList;
        C5410k52 c5410k52 = new C5410k52();
        new ArrayList();
        c5410k52.R = new Bundle();
        c5410k52.Q = this;
        Context context = this.a;
        c5410k52.O = context;
        Notification.Builder builderA = AbstractC1931So1.a(context, this.y);
        c5410k52.P = builderA;
        Notification notification = this.B;
        Resources resources = null;
        int i2 = 2;
        builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(this.h, (notification.flags & 128) != 0).setNumber(this.j).setProgress(this.p, this.q, this.r);
        IconCompat iconCompat = this.i;
        AbstractC1723Qo1.b(builderA, iconCompat == null ? null : AbstractC2582Yv0.f(iconCompat, context));
        builderA.setSubText(this.o).setUsesChronometer(this.m).setPriority(this.k);
        P63 p63 = this.n;
        if (p63 instanceof C1411No1) {
            C1411No1 c1411No1 = (C1411No1) p63;
            PendingIntent pendingIntent = c1411No1.S;
            C0268Co1 c0268Co1C = pendingIntent == null ? c1411No1.C(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, R.color.call_notification_decline_color, c1411No1.T) : c1411No1.C(R.drawable.ic_call_decline, R.string.call_notification_decline_action, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = c1411No1.R;
            C0268Co1 c0268Co1C2 = pendingIntent2 == null ? null : c1411No1.C(R.drawable.ic_call_answer, R.string.call_notification_answer_action, R.color.call_notification_answer_color, pendingIntent2);
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(c0268Co1C);
            ArrayList<C0268Co1> arrayList3 = ((C0892Io1) c1411No1.O).b;
            if (arrayList3 != null) {
                for (C0268Co1 c0268Co1 : arrayList3) {
                    if (c0268Co1.g) {
                        arrayList2.add(c0268Co1);
                    } else if (!c0268Co1.a.getBoolean("key_action_priority") && i2 > 1) {
                        arrayList2.add(c0268Co1);
                        i2--;
                    }
                    if (c0268Co1C2 != null && i2 == 1) {
                        arrayList2.add(c0268Co1C2);
                        i2--;
                    }
                }
            }
            if (c0268Co1C2 != null && i2 >= 1) {
                arrayList2.add(c0268Co1C2);
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                c5410k52.b((C0268Co1) it.next());
            }
        } else {
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                c5410k52.b((C0268Co1) it2.next());
            }
        }
        Bundle bundle2 = this.u;
        if (bundle2 != null) {
            ((Bundle) c5410k52.R).putAll(bundle2);
        }
        int i3 = Build.VERSION.SDK_INT;
        ((Notification.Builder) c5410k52.P).setShowWhen(this.l);
        AbstractC1515Oo1.i((Notification.Builder) c5410k52.P, this.s);
        AbstractC1515Oo1.g((Notification.Builder) c5410k52.P, null);
        AbstractC1515Oo1.j((Notification.Builder) c5410k52.P, null);
        AbstractC1515Oo1.h((Notification.Builder) c5410k52.P, false);
        AbstractC1619Po1.b((Notification.Builder) c5410k52.P, this.t);
        AbstractC1619Po1.c((Notification.Builder) c5410k52.P, this.v);
        AbstractC1619Po1.f((Notification.Builder) c5410k52.P, this.w);
        AbstractC1619Po1.d((Notification.Builder) c5410k52.P, this.x);
        AbstractC1619Po1.e((Notification.Builder) c5410k52.P, notification.sound, notification.audioAttributes);
        ArrayList arrayList4 = this.D;
        ArrayList<TB1> arrayList5 = this.c;
        if (i3 < 28) {
            if (arrayList5 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList5.size());
                for (TB1 tb1 : arrayList5) {
                    String str = tb1.c;
                    if (str == null) {
                        CharSequence charSequence = tb1.a;
                        str = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList.add(str);
                }
            }
            if (arrayList != null) {
                if (arrayList4 == null) {
                    arrayList4 = arrayList;
                } else {
                    C0346Di c0346Di = new C0346Di(arrayList4.size() + arrayList.size());
                    c0346Di.addAll(arrayList);
                    c0346Di.addAll(arrayList4);
                    arrayList4 = new ArrayList(c0346Di);
                }
            }
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                AbstractC1619Po1.a((Notification.Builder) c5410k52.P, (String) it3.next());
            }
        }
        ArrayList arrayList6 = this.d;
        if (arrayList6.size() > 0) {
            if (this.u == null) {
                this.u = new Bundle();
            }
            Bundle bundle3 = this.u.getBundle("android.car.EXTENSIONS");
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            int i4 = 0;
            while (i4 < arrayList6.size()) {
                String string = Integer.toString(i4);
                C0268Co1 c0268Co2 = (C0268Co1) arrayList6.get(i4);
                Bundle bundle6 = new Bundle();
                if (c0268Co2.b == null && (i = c0268Co2.h) != 0) {
                    c0268Co2.b = IconCompat.a(resources, "", i);
                }
                IconCompat iconCompat2 = c0268Co2.b;
                bundle6.putInt("icon", iconCompat2 != null ? iconCompat2.b() : 0);
                bundle6.putCharSequence("title", c0268Co2.i);
                bundle6.putParcelable("actionIntent", c0268Co2.j);
                Bundle bundle7 = c0268Co2.a;
                Bundle bundle8 = bundle7 != null ? new Bundle(bundle7) : new Bundle();
                ArrayList arrayList7 = arrayList6;
                bundle8.putBoolean("android.support.allowGeneratedReplies", c0268Co2.d);
                bundle6.putBundle("extras", bundle8);
                IS1[] is1Arr = c0268Co2.c;
                if (is1Arr == null) {
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[is1Arr.length];
                    if (is1Arr.length > 0) {
                        IS1 is1 = is1Arr[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle6.putParcelableArray("remoteInputs", bundleArr);
                bundle6.putBoolean("showsUserInterface", c0268Co2.e);
                bundle6.putInt("semanticAction", c0268Co2.f);
                bundle5.putBundle(string, bundle6);
                i4++;
                arrayList6 = arrayList7;
                resources = null;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (this.u == null) {
                this.u = new Bundle();
            }
            this.u.putBundle("android.car.EXTENSIONS", bundle3);
            ((Bundle) c5410k52.R).putBundle("android.car.EXTENSIONS", bundle4);
        }
        int i5 = Build.VERSION.SDK_INT;
        ((Notification.Builder) c5410k52.P).setExtras(this.u);
        AbstractC1827Ro1.e((Notification.Builder) c5410k52.P, null);
        AbstractC1931So1.b((Notification.Builder) c5410k52.P, 0);
        AbstractC1931So1.e((Notification.Builder) c5410k52.P, null);
        AbstractC1931So1.f((Notification.Builder) c5410k52.P, null);
        AbstractC1931So1.g((Notification.Builder) c5410k52.P, this.z);
        AbstractC1931So1.d((Notification.Builder) c5410k52.P, 0);
        if (!TextUtils.isEmpty(this.y)) {
            ((Notification.Builder) c5410k52.P).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i5 >= 28) {
            for (TB1 tb2 : arrayList5) {
                Notification.Builder builder = (Notification.Builder) c5410k52.P;
                tb2.getClass();
                AbstractC2035To1.a(builder, SB1.b(tb2));
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC2139Uo1.a((Notification.Builder) c5410k52.P, this.A);
            AbstractC2139Uo1.b((Notification.Builder) c5410k52.P, null);
        }
        if (this.C) {
            ((C0892Io1) c5410k52.Q).getClass();
            ((Notification.Builder) c5410k52.P).setVibrate(null);
            ((Notification.Builder) c5410k52.P).setSound(null);
            int i6 = notification.defaults & (-4);
            notification.defaults = i6;
            ((Notification.Builder) c5410k52.P).setDefaults(i6);
            ((C0892Io1) c5410k52.Q).getClass();
            if (TextUtils.isEmpty(null)) {
                AbstractC1515Oo1.g((Notification.Builder) c5410k52.P, "silent");
            }
            AbstractC1931So1.d((Notification.Builder) c5410k52.P, 1);
        }
        C0892Io1 c0892Io1 = (C0892Io1) c5410k52.Q;
        P63 p64 = c0892Io1.n;
        if (p64 != null) {
            p64.q(c5410k52);
        }
        Notification notificationBuild = ((Notification.Builder) c5410k52.P).build();
        if (p64 != null) {
            c0892Io1.n.getClass();
        }
        if (p64 != null && (bundle = notificationBuild.extras) != null) {
            p64.p(bundle);
        }
        return notificationBuild;
    }

    public final void d(int i, boolean z) {
        Notification notification = this.B;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public final void e(P63 p63) {
        if (this.n != p63) {
            this.n = p63;
            if (p63 != null) {
                p63.u(this);
            }
        }
    }
}
