package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1997Tf extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ Uri T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1997Tf(Context context, Uri uri, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = uri;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1997Tf) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1997Tf(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Context context;
        C5911ly1 c5911ly1;
        Object nu1;
        Object nu2;
        Gg3.i(obj);
        C2517Yf c2517Yf = C2517Yf.a;
        List list = C2517Yf.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            boolean z = true;
            context = this.S;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            C2517Yf c2517Yf2 = C2517Yf.a;
            try {
                if (context.getPackageManager().getLaunchIntentForPackage(((C0958Jf) next).a) == null) {
                    z = false;
                }
                nu2 = Boolean.valueOf(z);
            } catch (Throwable th) {
                nu2 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj2;
            }
            if (((Boolean) nu2).booleanValue()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            c5911ly1 = null;
            if (!it2.hasNext()) {
                break;
            }
            C0958Jf c0958Jf = (C0958Jf) it2.next();
            C2517Yf c2517Yf3 = C2517Yf.a;
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/jpeg");
            Uri uri = this.T;
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.putExtra("android.intent.extra.TEXT", this.U);
            intent.setPackage(c0958Jf.a);
            intent.setClipData(ClipData.newUri(context.getContentResolver(), "photo", uri));
            intent.addFlags(268435457);
            try {
                nu1 = context.getPackageManager().queryIntentActivities(intent, 65536);
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            Object obj3 = Q50.O;
            if (nu1 instanceof NU1) {
                nu1 = obj3;
            }
            ResolveInfo resolveInfo = (ResolveInfo) AbstractC6552oM.K((List) nu1);
            ActivityInfo activityInfo = resolveInfo != null ? resolveInfo.activityInfo : null;
            if (activityInfo == null) {
                intent = null;
            } else {
                intent.setClassName(activityInfo.packageName, activityInfo.name);
                try {
                    context.grantUriPermission(c0958Jf.a, uri, 1);
                } catch (Throwable unused) {
                }
            }
            if (intent != null) {
                c5911ly1 = new C5911ly1(c0958Jf, intent);
            }
        } while (c5911ly1 == null);
        return c5911ly1;
    }
}
