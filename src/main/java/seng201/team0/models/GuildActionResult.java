package seng201.team0.models;

/**
 * A record class for communication between GuildService and GuildScreenController.
 * @param success a boolean of whether the GuildService method was successful or not
 * @param errorMessage the error message to be displayed if the GuildService method was unsuccessful
 * @param item the item that is being equipped in the equipItem method in GuildService
 */
public record GuildActionResult(boolean success, String errorMessage, Item item) {

}