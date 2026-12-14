package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: hC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4640hC1 {
    public static final List a = AbstractC6820pM.i(new UB1(EnumC4104fC1.MAYA, "Maya", 1, Collections.singletonList("maya"), "the default; female, warm"), new UB1(EnumC4104fC1.FRIDAY, "Friday", 1, AbstractC6820pM.i("friday", "pro maya", "professional", "study mode", "study", "pro"), "a professional female assistant who calls the user Sir"), new UB1(EnumC4104fC1.VENOM, "Venom", 2, AbstractC6820pM.i("venom", "वेनम", "विनोम", "symbiote"), "a deep male symbiote"), new UB1(EnumC4104fC1.JARVIS, "Jarvis", 2, AbstractC6820pM.i("jarvis", "जार्विस", "work mode", "work", "office"), "a male machine for work: calm, brief, no small talk"));

    public static UB1 a(EnumC4104fC1 enumC4104fC1) {
        for (UB1 ub1 : a) {
            if (ub1.a == enumC4104fC1) {
                return ub1;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static boolean b(EnumC4104fC1 enumC4104fC1) {
        return a(enumC4104fC1).c == 1;
    }
}
