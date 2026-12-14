package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Ja, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0938Ja implements InterfaceC7258r00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0938Ja(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        ME2 me2;
        switch (this.a) {
            case 0:
                ((Context) this.b).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C1042Ka) this.c);
                break;
            case 1:
                ((Context) this.b).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C1146La) this.c);
                break;
            case 2:
                ((C1192Ll1) this.b).V.f((InterfaceC5485kN0) this.c);
                break;
            case 3:
                ((BA0) this.b).a.n((C9184yA0) this.c);
                break;
            case 4:
                ((BK0) this.b).c.add(this.c);
                break;
            case 5:
                Iterator it = ((List) ((InterfaceC2232Vl2) this.b).getValue()).iterator();
                while (it.hasNext()) {
                    ((ZP) this.c).b().b((C1192Ll1) it.next());
                }
                break;
            case 6:
                C5730lH1 c5730lH1 = (C5730lH1) this.b;
                if (AbstractC2894ag3.b(c5730lH1.t, (String) this.c)) {
                    c5730lH1.t = null;
                }
                break;
            case 7:
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.b;
                BK1 bk1 = (BK1) interfaceC6123mk1.getValue();
                if (bk1 != null) {
                    AK1 ak1 = new AK1(bk1);
                    C1703Qj1 c1703Qj1 = (C1703Qj1) this.c;
                    if (c1703Qj1 != null) {
                        c1703Qj1.b(ak1);
                    }
                    interfaceC6123mk1.setValue(null);
                }
                break;
            case 8:
                ((LA2) this.b).d.remove((InterfaceC0139Bi0) this.c);
                break;
            case 9:
                ((OE2) this.b).j.remove((OE2) this.c);
                break;
            case 10:
                OE2 oe2 = (OE2) this.b;
                oe2.getClass();
                IE2 ie2 = (IE2) ((JE2) this.c).b.getValue();
                if (ie2 != null && (me2 = ie2.O) != null) {
                    oe2.i.remove(me2);
                    break;
                }
                break;
            case 11:
                ((OE2) this.b).i.remove((ME2) this.c);
                break;
            case 12:
                AbstractC9301yc3.c((MediaPlayer[]) this.b, (InterfaceC6123mk1) this.c);
                break;
            default:
                C7930tV2 c7930tV2 = (C7930tV2) this.b;
                int i = c7930tV2.t - 1;
                c7930tV2.t = i;
                if (i == 0) {
                    Field field = EL2.a;
                    View view = (View) this.c;
                    AbstractC8694wL2.u(view, null);
                    EL2.f(view, null);
                    view.removeOnAttachStateChangeListener(c7930tV2.u);
                }
                break;
        }
    }
}
