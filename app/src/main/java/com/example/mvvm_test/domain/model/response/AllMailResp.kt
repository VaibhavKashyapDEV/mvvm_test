package com.example.mvvm_test.domain.model.response

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class AllMailResp(
    @SerialName("meta")
    val meta: Meta,
    @SerialName("notifications")
    val notifications: List<Notification>,
    @SerialName("response")
    val response: Response
)

@Serializable
data class Meta(
    @SerialName("code")
    val code: Int,
    @SerialName("requestId")
    val requestId: String
)

@Serializable
data class Notification(
    @SerialName("item")
    val item: Item,
    @SerialName("type")
    val type: String
)

@Serializable
data class Response(
    @SerialName("confident")
    val confident: Boolean,
    @SerialName("venues")
    val venues: List<Venue>
)

@Serializable
data class Item(
    @SerialName("unreadCount")
    val unreadCount: Int
)

@Serializable
data class Venue(
    @SerialName("allowMenuUrlEdit")
    val allowMenuUrlEdit: Boolean,
    @SerialName("beenHere")
    val beenHere: BeenHere,
    @SerialName("categories")
    val categories: List<Category>,
    @SerialName("contact")
    val contact: Contact,
    @SerialName("createdAt")
    val createdAt: Int,
    @SerialName("explanation")
    val explanation: String,
    @SerialName("hasMenu")
    val hasMenu: Boolean,
    @SerialName("header")
    val header: String,
    @SerialName("hereNow")
    val hereNow: HereNow,
    @SerialName("id")
    val id: String,
    @SerialName("location")
    val location: Location,
    @SerialName("menu")
    val menu: Menu,
    @SerialName("name")
    val name: String,
    @SerialName("reservationProviders")
    val reservationProviders: List<ReservationProvider>,
    @SerialName("stats")
    val stats: Stats,
    @SerialName("storeId")
    val storeId: String,
    @SerialName("url")
    val url: String,
    @SerialName("venueChains")
    val venueChains: List<VenueChain>,
    @SerialName("venuePage")
    val venuePage: VenuePage,
    @SerialName("venueRatingBlacklisted")
    val venueRatingBlacklisted: Boolean,
    @SerialName("verified")
    val verified: Boolean
)

@Serializable
data class BeenHere(
    @SerialName("lastCheckinExpiredAt")
    val lastCheckinExpiredAt: Int
)

@Serializable
data class Category(
    @SerialName("categoryCode")
    val categoryCode: Int,
    @SerialName("icon")
    val icon: Icon,
    @SerialName("id")
    val id: String,
    @SerialName("mapDarkTextColor")
    val mapDarkTextColor: String,
    @SerialName("mapIcon")
    val mapIcon: String,
    @SerialName("mapTextColor")
    val mapTextColor: String,
    @SerialName("name")
    val name: String,
    @SerialName("pluralName")
    val pluralName: String,
    @SerialName("primary")
    val primary: Boolean,
    @SerialName("shortName")
    val shortName: String
)

@Serializable
data class Contact(
    @SerialName("email")
    val email: String,
    @SerialName("facebook")
    val facebook: String,
    @SerialName("facebookName")
    val facebookName: String,
    @SerialName("facebookUsername")
    val facebookUsername: String,
    @SerialName("formattedPhone")
    val formattedPhone: String,
    @SerialName("instagram")
    val instagram: String,
    @SerialName("phone")
    val phone: String,
    @SerialName("twitter")
    val twitter: String
)

@Serializable
data class HereNow(
    @SerialName("count")
    val count: Int,
    @SerialName("groups")
    val groups: List<Any>,
    @SerialName("summary")
    val summary: String
)

@Serializable
data class Location(
    @SerialName("address")
    val address: String,
    @SerialName("cc")
    val cc: String,
    @SerialName("city")
    val city: String,
    @SerialName("country")
    val country: String,
    @SerialName("crossStreet")
    val crossStreet: String,
    @SerialName("distance")
    val distance: Int,
    @SerialName("formattedAddress")
    val formattedAddress: List<String>,
    @SerialName("labeledLatLngs")
    val labeledLatLngs: List<LabeledLatLng>,
    @SerialName("lat")
    val lat: Double,
    @SerialName("lng")
    val lng: Double,
    @SerialName("neighborhood")
    val neighborhood: String,
    @SerialName("postalCode")
    val postalCode: String,
    @SerialName("state")
    val state: String
)

@Serializable
data class Menu(
    @SerialName("anchor")
    val anchor: String,
    @SerialName("externalUrl")
    val externalUrl: String,
    @SerialName("label")
    val label: String,
    @SerialName("mobileUrl")
    val mobileUrl: String,
    @SerialName("type")
    val type: String,
    @SerialName("url")
    val url: String
)

@Serializable
data class ReservationProvider(
    @SerialName("id")
    val id: String,
    @SerialName("provider")
    val provider: Provider,
    @SerialName("url")
    val url: String
)

@Serializable
data class Stats(
    @SerialName("checkinsCount")
    val checkinsCount: Int,
    @SerialName("tipCount")
    val tipCount: Int,
    @SerialName("usersCount")
    val usersCount: Int
)

@Serializable
data class VenueChain(
    @SerialName("id")
    val id: String,
    @SerialName("uuid")
    val uuid: String
)

@Serializable
data class VenuePage(
    @SerialName("id")
    val id: String
)

@Serializable
data class Icon(
    @SerialName("prefix")
    val prefix: String,
    @SerialName("suffix")
    val suffix: String
)

@Serializable
data class LabeledLatLng(
    @SerialName("label")
    val label: String,
    @SerialName("lat")
    val lat: Double,
    @SerialName("lng")
    val lng: Double
)

@Serializable
data class Provider(
    @SerialName("id")
    val id: String,
    @SerialName("label")
    val label: String,
    @SerialName("name")
    val name: String
)




