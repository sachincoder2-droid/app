package defpackage;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class PZ implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC6289nN0, InterfaceC4413gM2, InterfaceC2350Wp0, YX1 {
    public static final Object X = null;
    public final String O = UUID.randomUUID().toString();
    public final EnumC3344cN0 P;
    public final C6825pN0 Q;
    public final C7416rb R;
    public final OZ S;
    public final boolean T;
    public final int U;
    public boolean V;
    public boolean W;

    public PZ() {
        new C7398rW2(20);
        this.P = EnumC3344cN0.S;
        new C1807Rj1();
        new AtomicInteger();
        new ArrayList();
        this.Q = new C6825pN0(this);
        this.R = new C7416rb(this);
        new RunnableC5804la(this, 2);
        new NZ(this);
        this.S = new OZ(this);
        this.T = true;
        this.U = -1;
        new C6666om0(this, 17);
    }

    @Override // defpackage.YX1
    public final U70 b() {
        return (U70) this.R.R;
    }

    @Override // defpackage.InterfaceC2350Wp0
    public final InterfaceC3610dM2 c() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // defpackage.InterfaceC4413gM2
    public final C4145fM2 e() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // defpackage.InterfaceC6289nN0
    public final C6825pN0 f() {
        return this.Q;
    }

    public final int g() {
        return this.P.ordinal();
    }

    public final C7398rW2 h() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final void i() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View j() {
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.V) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        if (this.W) {
            return;
        }
        this.W = true;
        this.V = true;
        if (this.U < 0) {
            C6137mo c6137mo = new C6137mo(h());
            c6137mo.a(new C6912ph0(3, this));
            c6137mo.c(true);
        } else {
            C7398rW2 c7398rW2H = h();
            int i = this.U;
            if (i < 0) {
                throw new IllegalArgumentException(AbstractC6494o8.j("Bad id: ", i));
            }
            c7398rW2H.getClass();
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.O);
        sb.append(")");
        return sb.toString();
    }
}
