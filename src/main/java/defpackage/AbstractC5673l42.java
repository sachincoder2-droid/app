package defpackage;

import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: l42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5673l42 {
    public static final AtomicInteger a = new AtomicInteger(0);

    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new ClearAndSetSemanticsElement(interfaceC0139Bi0));
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new AppendedSemanticsElement(interfaceC0139Bi0, z));
    }
}
