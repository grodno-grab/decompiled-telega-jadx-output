package ru.dahl.messenger.data.entity;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Promo.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class PromoClickType {
    private final String value;

    public /* synthetic */ PromoClickType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: Promo.kt */
    public static final class Body extends PromoClickType {
        public static final Body INSTANCE = new Body();

        private Body() {
            super("body", null);
        }
    }

    private PromoClickType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: Promo.kt */
    public static final class PrimaryButton extends PromoClickType {
        public static final PrimaryButton INSTANCE = new PrimaryButton();

        private PrimaryButton() {
            super("primary_button", null);
        }
    }

    /* JADX INFO: compiled from: Promo.kt */
    public static final class SecondaryButton extends PromoClickType {
        public static final SecondaryButton INSTANCE = new SecondaryButton();

        private SecondaryButton() {
            super("secondary_button", null);
        }
    }

    /* JADX INFO: compiled from: Promo.kt */
    public static final class LinkButton extends PromoClickType {
        public static final LinkButton INSTANCE = new LinkButton();

        private LinkButton() {
            super("link_button", null);
        }
    }
}
