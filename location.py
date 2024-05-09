import phonenumbers
from phonenumbers import geocoder
import folium
from test import number
checknumber=phonenumbers.parse(number)
numberlocation=geocoder.description_for_number(checknumber,"en")
print(numberlocation)

from phonenumbers import carrier
serviceprovider=phonenumbers.parse(number)
print(carrier.name_for_number(serviceprovider,"en"))

from opencage.geocoder import OpenCageGeocode
geocoder=OpenCageGeocode(key)
results=geocoder.geocode(query)
lat=results[0]['geometry']['lat']
lng=results[0]['geometry']['lng']

print(lat,lng)